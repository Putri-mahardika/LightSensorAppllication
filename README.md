# Light Sensor Application (Lightsesnsorapplicaction)

Aplikasi Android sederhana yang dibuat menggunakan bahasa pemrograman **Java** untuk mendeteksi dan menampilkan intensitas cahaya lingkungan secara *real-time* menggunakan sensor cahaya bawaan perangkat (`Sensor.TYPE_LIGHT`).

## 📱 Fitur Utama
- **Deteksi Sensor Cahaya (Lux):** Menggunakan `SensorManager` dan `SensorEventListener` untuk memantau perubahan intensitas cahaya di sekitar perangkat.
- **Klasifikasi Kategori Cahaya:** Menampilkan deskripsi kondisi pencahayaan berdasarkan nilai lux yang terdeteksi:
  - `0` lux: **Pitch black** (Gelap gulita)
  - `1 - 10` lux: **Dark** (Gelap)
  - `11 - 50` lux: **Grey** (Redup / Abu-abu)
  - `51 - 5000` lux: **Normal** (Normal / Standar ruangan)
  - `5001 - 25000` lux: **Incredibly bright** (Sangat terang / Outdoor)
  - `> 25000` lux: **This light will blind you** (Silau / Sangat ekstrem)
- **Manajemen Siklus Hidup (Lifecycle Aware):** Secara otomatis mendaftarkan *sensor listener* saat aplikasi aktif (`onResume`) dan melepasnya saat aplikasi dijeda (`onPause`) untuk menghemat baterai dan sumber daya sistem.
- **Fallback Handling:** Menampilkan pesan pemberitahuan jika perangkat tidak memiliki sensor cahaya fisik.

---

## 🛠️ Tech Stack & Konfigurasi
- **Bahasa:** Java
- **Minimum SDK:** API 24 (Android 7.0 Nougat)
- **Target SDK / Compile SDK:** API 37
- **UI Framework:** Android Views (`RelativeLayout`, `TextView`)
- **Komponen Utama:**
  - `MainActivity.java`: Logika utama untuk interaksi dengan `SensorManager`.
  - `activity_main.xml`: Antarmuka pengguna sederhana menampilkan teks sensor.

---

## 🚀 Cara Menjalankan Proyek
1. Clone atau buka proyek ini di **Android Studio**.
2. Lakukan *Gradle Sync* jika diperlukan.
3. Jalankan aplikasi pada perangkat fisik (disarankan, karena emulator memerlukan simulasi sensor cahaya) atau emulator yang mendukung sensor cahaya (`Sensor.TYPE_LIGHT`).
4. Uji perubahan intensitas cahaya di sekitar perangkat untuk melihat perubahan nilai lux dan deskripsi kondisinya pada layar.

---

## 📂 Struktur Proyek
```text
Lightsesnsorapplicaction/
├── app/
│   ├── src/main/
│   │   ├── java/com/mobappdev/lightsesnsorapplicaction/
│   │   │   └── MainActivity.java       # Logika sensor & UI update
│   │   ├── res/
│   │   │   ├── layout/
│   │   │   │   └── activity_main.xml   # Tampilan antarmuka (TextView)
│   │   │   └── values/                 # Tema, warna, dan string
│   │   └── AndroidManifest.xml         # Konfigurasi aplikasi
└── build.gradle.kts                    # Konfigurasi Gradle proyek
```

---
*Dikembangkan untuk kebutuhan pembelajaran Mobile Application Development.*
