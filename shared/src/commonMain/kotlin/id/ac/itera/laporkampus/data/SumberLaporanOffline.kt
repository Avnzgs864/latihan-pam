package id.ac.itera.laporkampus.data

import app.cash.sqldelight.coroutines.asFlow
import app.cash.sqldelight.coroutines.mapToList
import app.cash.sqldelight.coroutines.mapToOneOrNull
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.db.LaporanEntity
import id.ac.itera.laporkampus.model.Laporan
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext

fun LaporanEntity.keLaporan() =
    LaporanDto(id.toInt(), judul, lokasi, status, petugas, catatan).keLaporan()

fun pantauSemua(db: LaporKampusDb): Flow<List<Laporan>> =
    db.laporanQueries.semua()
        .asFlow()
        .mapToList(Dispatchers.Default)
        .map { daftar -> daftar.map { it.keLaporan() } }

class SumberLaporanOffline(
    private val db: LaporKampusDb,
    private val api: LaporanApi
) : Sumber<Laporan> {
    private val q = db.laporanQueries

    fun pantauSemua(): Flow<List<Laporan>> = pantauSemua(db)

    suspend fun segarkan() {
        val dariServer = api.semua()
        withContext(Dispatchers.Default) {
            db.transaction {
                q.hapusSemua()
                dariServer.forEach { simpanLokal(it) }
            }
        }
    }

    override suspend fun semua(): List<Laporan> = pantauSemua().first()

    override suspend fun ambil(id: Int): Laporan = try {
        api.ambil(id).also { simpanLokal(it) }.keLaporan()
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        if (e.tidakDitemukan()) throw e
        q.byId(id.toLong()).executeAsOneOrNull()?.keLaporan() ?: throw e
    }

    override fun pantau(id: Int): Flow<Laporan> =
        q.byId(id.toLong()).asFlow().mapToOneOrNull(Dispatchers.Default).filterNotNull().map { it.keLaporan() }

    override suspend fun kirim(baru: Laporan): Laporan =
        api.kirim(LaporanBaruDto(baru.judul, baru.lokasi)).also { simpanLokal(it) }.keLaporan()

    override suspend fun ubah(data: Laporan): Laporan =
        api.ubah(data.keDto()).also { simpanLokal(it) }.keLaporan()

    private fun simpanLokal(d: LaporanDto) {
        q.simpan(d.id.toLong(), d.judul, d.lokasi, d.status, d.petugas, d.catatan)
    }
}
