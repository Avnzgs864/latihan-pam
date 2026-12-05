This is a Kotlin Multiplatform project targeting Android, Desktop (JVM).

* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location.

### Server API (minggu 6)

Aplikasi mengambil data laporan dari mock server Ktor di modul [/server](./server).

- Jalankan server: `./gradlew :server:run` (opsional `JEDA_MS=3000` untuk mensimulasikan jaringan lambat, `PORT` untuk ganti port)
- Alamat API dari emulator Android: `http://10.0.2.2:8080/laporan`
- Alamat API dari desktop: `http://localhost:8080/laporan` (bisa diganti lewat variabel `LAPORKAMPUS_URL`)
- Di Android 17 ke atas aplikasi meminta izin perangkat sekitar (`ACCESS_LOCAL_NETWORK`) agar boleh menghubungi 10.0.2.2

| Method | Path | Fungsi | Respons |
|---|---|---|---|
| GET | /laporan | ambil semua laporan | 200 |
| GET | /laporan/{id} | ambil satu laporan | 200 atau 404 |
| POST | /laporan | buat laporan baru | 201 atau 400 |
| PUT | /laporan/{id} | ubah laporan | 200 atau 404 |
| DELETE | /laporan/{id} | hapus laporan | 204 atau 404 |

### Running the apps

Use the run configurations provided by the run widget in your IDE's toolbar. You can also use these commands and options:

- Android app: `./gradlew :androidApp:assembleDebug`
- Desktop app:
  - Hot reload: `./gradlew :desktopApp:hotRun --auto`
  - Standard run: `./gradlew :desktopApp:run`

### Running tests

Use the run button in your IDE's editor gutter, or run tests using Gradle tasks:

- Android tests: `./gradlew :shared:testAndroidHostTest`
- Desktop tests: `./gradlew :shared:jvmTest`

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…
