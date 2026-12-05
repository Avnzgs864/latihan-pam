package id.ac.itera.laporkampus.data

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import id.ac.itera.laporkampus.db.LaporKampusDb
import java.io.File
import java.util.Properties

actual class DriverFactory(private val berkas: File = File(System.getProperty("user.home"), ".laporkampus/laporkampus.db")) {
    actual fun createDriver(): SqlDriver {
        berkas.parentFile?.mkdirs()
        return JdbcSqliteDriver("jdbc:sqlite:${berkas.absolutePath}", Properties(), LaporKampusDb.Schema)
    }
}
