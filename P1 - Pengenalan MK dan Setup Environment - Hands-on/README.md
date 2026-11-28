# Latihan Mandiri (HandsOn) - P1
Berdasarkan modul pertemuan 1 terdapat beberapa latihan mandiri yang harus dikerjakan. Berikut untuk hasil latihan mandiri yang telah dikerjakan.

## HandsOn 2: Tombol Tambah dan Kurang
Kode logikan program di buat pada `shared\src\commonMain\kotlin\org\handson\p1\latihan\Handson2Counter.kt` dipanggil di dalam `shared\src\commonMain\kotlin\org\handson\p1\App.kt` dan di jalankan di masing-masing platform. Berikut potongan kode yang digunakan dan di tambahkan pada latihan mandiri ini.
* Import Library
  ``` python
  import androidx.compose.runtime.mutableStateOf
  import androidx.compose.runtime.remember
  import androidx.compose.runtime.getValue
  import androidx.compose.runtime.setValue
  ```
* Variabel Penampung Nilai (`count`)
  ``` python
  var count by remember { mutableStateOf(0) }
  ```
* Kode Logika Tombol Penambah & Pengurang
  ``` python
  Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Counter")
        Text("Nilai: $count") // TODO 2: ganti "???" dengan nilai count

        Row {
            Button(onClick = { /* TODO 3: tambah count */ count++ }) {
                Text("+")
            }
            Button(onClick = { /* TODO 4: kurangi count */ count-- }) {
                Text("-")
            }
        }
    }
  ```

Tangkapan layar dari masing-masing platform:
* Dekstop/JVM  
  <img src="Screenshot 2026-11-28 000627.png" alt="Tampilan HandsOn 2" width="400" />

* Android  
  <img src="Screenshot_20261128_004539.png" alt="Tampilan HandsOn 2" width="200" />

## HandsOn 1: Informasi Platform
Kode logikan program di buat pada `shared\src\commonMain\kotlin\org\handson\p1\latihan\Handson1PlatformInfo.kt` dipanggil di dalam `shared\src\commonMain\kotlin\org\handson\p1\App.kt` dan di jalankan di masing-masing platform. Berikut potongan kode yang digunakan dan di tambahkan pada latihan mandiri ini.
* Import Library
  ``` python
  import org.handson.p1.getPlatform
  ```
* Fungsi Mengambil Informasi PLatform dan Menampilkannya `getGreetingMessage()`
  ``` python
  fun getGreetingMessage(): String {
    // Kode kamu di sini...
    val platformName = getPlatform()
    val greeting = "Halo Habbi Widagdo (NIM 123140204) dari $platformName"
    return greeting
  }
  ```
* Fungsi Membungkus `getGreetingMessage()` Menjadi `Handson1Screen()`
  ``` python
  @Composable
  fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Expect/Actual")
        Text(getGreetingMessage())
    }
  }
  ```
Tangkapan layar dari masing-masing platform:
* Dekstop/JVM  
  <img src="Screenshot 2026-11-28 104308.png" alt="Tampilan HandsOn 1" width="400" />

* Android  
  <img src="Screenshot_20261128_104602.png" alt="Tampilan HandsOn 1" width="200" />