package id.ac.itera.laporkampus.di

import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.data.LaporanApi
import id.ac.itera.laporkampus.data.PenyimpanDraf
import id.ac.itera.laporkampus.data.Sumber
import id.ac.itera.laporkampus.data.SumberDraf
import id.ac.itera.laporkampus.data.SumberLaporanOffline
import id.ac.itera.laporkampus.data.buatClient
import id.ac.itera.laporkampus.db.LaporKampusDb
import id.ac.itera.laporkampus.ui.AsistenViewModel
import id.ac.itera.laporkampus.ui.DaftarViewModel
import id.ac.itera.laporkampus.ui.DetailViewModel
import id.ac.itera.laporkampus.ui.FormLaporanViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule = module {
    single { LaporKampusDb(get<DriverFactory>().createDriver()) }
    single { buatClient() }
    single { LaporanApi(get()) }
    single { SumberLaporanOffline(get(), get()) } bind Sumber::class
    single<PenyimpanDraf> { SumberDraf(get<LaporKampusDb>().drafQueries) }
}

val uiModule = module {
    viewModel { DaftarViewModel(get()) }
    viewModel { FormLaporanViewModel(get(), get()) }
    viewModel { AsistenViewModel(get()) }
    viewModel { (id: Int) -> DetailViewModel(id, get(), getOrNull()) }
}
