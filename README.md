# WALI CarLink - Wuling Almaz Customization Project

Source code aplikasi **WALI CarLink** yang dioptimalkan secara khusus untuk Head Unit **Wuling Almaz / Almaz RS** (Pateo Smart Multimedia System 10.4-inch Vertical Touchscreen, OS Android 7.1.1 Nougat).

Terhubung langsung dengan backend server komunitas WALI: [https://carlink.almazindonesia.id](https://carlink.almazindonesia.id).

---

## 📌 Ringkasan Pembaruan (Almaz Edition)

1. **Kompatibilitas Layar Vertikal 10.4-inch**:
   - `android:screenOrientation="portrait"` dikunci pada `CarMainActivity` di `AndroidManifest.xml` agar tampilan dashboard pas dan proporsional pada layar sentuh vertikal 10.4" Almaz.
   - Branding dan visual dashboard diperbarui menjadi **WULING | ALMAZ RS (WALI)** dengan logo perisai emas resmi WALI Carlink.

2. **Speedometer Live Telemetri (GPS Fallback)**:
   - Karena Head Unit Android 7.1.1 Pateo Almaz tidak menjalankan service `android.car.Car` (Android Automotive OS), sistem otomatis mengaktifkan fallback `LocationManager` (`GPS_PROVIDER`).
   - Sinyal GPS satelit bawaan mobil membaca kecepatan riil kendaraan (km/h) dan menggerakkan jarum speedometer digital secara akurat saat mobil melaju.

3. **Data Kendaraan Wuling Almaz RS (`wuling_almaz_vehicle_data.json`)**:
   - Aset profil telemetri disesuaikan dengan spesifikasi Almaz 1.5L Turbo CVT (140 HP / 250 Nm).
   - Kalibrasi sensor TPMS (Tire Pressure Monitoring System) standar Almaz: 33.5 - 34.0 PSI (2.3 bar).
   - Kapasitas tangki bensin 52 Liter (cruising range ~485 km) dan integrasi status AC Pateo.

4. **Native YouTube Player Engine (`com.j5evo.carlink.youtube`)**:
   - Pemutar video berbasis native hardware-accelerated (`MediaPlayer` + `TextureView` dengan `MediaCodec` H.264/AAC), sangat hemat daya (CPU <8%, RAM ~35MB) sehingga terhindar dari panas berlebih dan lag pada chipset Head Unit.
   - Kategori video terkurasi untuk komunitas WALI (Tips & Review Almaz RS, Panduan Fitur WIND & IoV, Musik, Berita).

5. **Safety Driving Interlock & Audio WIND Support**:
   - Saat mobil melaju, layar video otomatis ditutup oleh overlay keamanan berkendara (*Driving Safety HUD*), sedangkan audio tetap berputar lancar melalui sistem speaker kabin Wuling Almaz.
   - Mendukung audio ducking agar panduan suara **WIND (Wuling Indonesian Command)** tetap terdengar jelas.

6. **Koneksi Backend & Validasi Lisensi WALI**:
   - Validasi Device ID permanen (DRM SHA-256), aktivasi lisensi resmi, dan masa uji coba terhubung ke `https://carlink.almazindonesia.id/api/carlink/...`.

---

## 📁 Struktur Direktori

```text
carlink_source/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/j5evo/carlink/
│   │       │       ├── car/           # CarMainActivity (Layar 10.4"), Speedometer, CarNavScreen
│   │       │       ├── license/       # LicenseManager & MemberCardLoader (API carlink.almazindonesia.id)
│   │       │       ├── theme/         # DashboardTheme (WALI Royal Amber Gold, Cyber Cyan, dll.)
│   │       │       ├── ui/phone/      # PhoneMainActivity (dengan tombol 'Buka Layar Dashboard CarLink HU 10.4"')
│   │       │       ├── vehicle/       # VehicleTelemetryManager (GPS Speedometer & Data Almaz)
│   │       │       ├── youtube/       # Native YouTube Player & Stream Engine
│   │       │       └── voice/         # AI Co-Pilot Assistant
│   │       ├── res/                   # Layout vertikal 10.4", Icon Emas WALI, Drawables, Values
│   │       └── assets/                # wuling_almaz_vehicle_data.json, Voice cache, Shaders
│   └── build.gradle                   # Konfigurasi Gradle App (minSdkVersion 24, targetSdkVersion 34)
├── gradle/
│   └── wrapper/                       # Gradle Wrapper (Gradle 8.10.2)
├── build.gradle                       # Root Gradle configuration
├── settings.gradle                    # rootProject.name = 'WALI Carlink'
└── README.md                          # Dokumentasi teknis proyek ini
```

---

## 🛠️ Panduan Build & Debug di Android Studio

1. **Membuka Proyek**:
   - Di Android Studio, pilih **File ➔ Open...** dan pilih folder:
     ```text
     D:\WALI FIX\Carlink\SC Android\carlink_source
     ```
2. **Gradle Sync**:
   - Tunggu proses sinkronisasi Gradle selesai secara otomatis.
3. **Menjalankan Aplikasi**:
   - Pilih modul **`app`** pada konfigurasi run toolbar.
   - Klik tombol **Run** (`Shift + F10`) atau **Debug** (`Shift + F9`).
   - Pada layar awal aplikasi di HP/Emulator, klik tombol:
     `"🚗 Buka Layar Dashboard CarLink (HU 10.4")"`
     untuk langsung membuka antarmuka dashboard penuh Wuling Almaz.

---

## 🚗 Proyek Pendukung Lainnya
Untuk RnD aplikasi pelengkap lainnya:
- **WALI Auto (HeadUnit Reloaded khusus Almaz RS)**: [D:\WALI FIX\Android Auto](file:///D:/WALI%20FIX/Android%20Auto)
- **Backend & Admin Panel Web**: [D:\WALI FIX\Carlink\source-web](file:///D:/WALI%20FIX/Carlink/source-web)
