package id.ac.itera.laporkampus

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.db.LaporanEntity
import java.util.Properties

fun main() {
    val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY, Properties(), LaporKampusDb.Schema)
    val db = LaporKampusDb(driver)
    val q = db.laporanQueries

    q.simpan(7, "AC mati", "GKU 1 R201", "Diproses", "Pak Joko", null)
    q.simpan(8, "Kursi patah", "GKU 2 R305", "Baru", null, null)

    val semua: List<LaporanEntity> = q.semua().executeAsList()
    println("Isi tabel (${semua.size} baris):")
    semua.forEach { println(it) }

    val satu: LaporanEntity? = q.byId(7).executeAsOneOrNull()
    println("byId(7): $satu")
    println("byId(99): ${q.byId(99).executeAsOneOrNull()}")

    q.simpan(8, "Kursi patah", "GKU 2 R305", "Selesai", null, "Kursi diganti")
    println("Setelah simpan id 8 lagi: ${q.semua().executeAsList().map { "${it.id} ${it.status}" }}")
    driver.close()
}
