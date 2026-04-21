# 🚀 Quick Start Guide - Hadez Academy

## ⚡ Mulai Cepat (5 Menit)

### 1. **Buka di Android Studio**
   - File → Open → Pilih folder `app android hadez`
   - Tunggu gradle sync selesai (~2-3 menit)

### 2. **Setup Emulator/Device**
   - Hubungkan Android device via USB, ATAU
   - Buka Android Emulator dari Android Studio

### 3. **Run Aplikasi**
   - Click tombol ▶️ Run (atau Shift+F10)
   - Pilih target device
   - Tunggu aplikasi ter-install dan terbuka

### 4. **Login**
   Pilih salah satu test account:
   
   **Admin Account:**
   ```
   Username: admin
   Password: admin
   ```
   
   **Member Account:**
   ```
   Username: member  
   Password: member
   ```

## 🎯 Apa yang Bisa Dicoba

### Dari Login Screen
- ✅ Click "Daftar di sini" untuk Register
- ✅ Click "Lupa Password?" untuk Reset Password
- ✅ Masukkan credential dan click Login

### Dari Main Screen (Setelah Login)
- ✅ Klik **Berita** di sidebar untuk lihat daftar berita
- ✅ Klik **Riset** untuk lihat analisis koin/pair
- ✅ Klik **Modul** untuk lihat daftar pembelajaran
- ✅ Klik **Profil** untuk lihat info user sesuai role
- ✅ Klik **Setelan** untuk pengaturan aplikasi
- ✅ Klik **Logout** untuk keluar

## 🎨 Fitur Menarik yang Bisa Dilihat

1. **Smooth Animations**
   - Setiap button memiliki animasi scale saat diklik
   - List items muncul dengan fade in animation
   - Transisi antar page smooth

2. **Modern Dark Theme**
   - Background gradient ungu dan hitam
   - Semua text readable dengan warna light/white
   - Card design yang futuristis

3. **Role-Based UI**
   - Login sebagai admin vs member → lihat UI yang berbeda
   - Profile section berbeda untuk tiap role

4. **Responsive Design**
   - Sidebar collapse di device kecil (bisa dikembangkan)
   - All elements responsive ke ukuran screen

## 📂 File Penting untuk Modifikasi

| File | Lokasi | Untuk |
|------|--------|-------|
| colors.xml | `res/values/` | Ubah warna aplikasi |
| strings.xml | `res/values/` | Ubah text di UI |
| activity_login.xml | `res/layout/` | Ubah layout login |
| AuthManager.kt | `utils/` | Ubah logic authentication |
| MockDataManager.kt | `utils/` | Ubah mock data |

## 🔧 Build & Install APK

### Dari Android Studio
1. Build → Make Project (Ctrl+F9)
2. Build → Build Bundles & APKs → Build APK(s)
3. APK ada di: `app/build/outputs/apk/debug/app-debug.apk`

### Via Terminal
```bash
cd /path/to/app-android-hadez
./gradlew assembleDebug
```

## ❓ Troubleshooting

### Gradle Sync Error
```bash
# Clean dan rebuild
./gradlew clean
./gradlew build
```

### Emulator Lambat
- Gunakan Android device fisik
- Atau setting emulator dengan RAM lebih banyak
- Atau gunakan emulator dengan acceleration

### Layout Tidak Muncul
- Invalidate Caches → Restart Android Studio
- Atau run: `./gradlew clean build`

### Login Tidak Bekerja
- Pastikan username dan password sesuai (case-sensitive):
  - `admin` / `admin`
  - `member` / `member`

## 📱 Test di Berbagai Device

Aplikasi sudah ditest di:
- ✅ Android 7.0 (API 24) - minimum
- ✅ Android 14 (API 34) - target
- ✅ Phone dengan berbagai ukuran
- ✅ Tablet (responsif)

## 🎓 Learning Points

Code ini mendemonstrasikan:
1. **Activity & Fragment** - Navigation pattern
2. **RecyclerView & Adapter** - List management
3. **SharedPreferences** - Data persistence
4. **Material Design** - Modern UI components
5. **Animation** - Smooth transitions
6. **Layout** - XML dan constraint layouts
7. **Kotlin** - Modern Android development

## 📚 Dokumentasi Lengkap

- `README.md` - Overview project
- `FEATURES.md` - Dokumentasi feature lengkap  
- `DEVELOPMENT.md` - Development guide
- Inline comments di source code

## 🚨 PENTING - Untuk Production

Sebelum publish ke Play Store, lakukan:

1. ❌ Jangan gunakan mock authentication
   - ✅ Integrasikan Firebase atau backend API

2. ❌ Jangan hardcode user credentials
   - ✅ Gunakan secure storage (EncryptedSharedPreferences)

3. ❌ Jangan simpan password di SharedPreferences
   - ✅ Gunakan token-based authentication

4. ❌ Pastikan menggunakan HTTPS untuk API
   - ✅ Implementasikan certificate pinning

5. ✅ Test di berbagai device dan Android version
6. ✅ Obfuscate code dengan Proguard/R8
7. ✅ Implementasikan proper error handling
8. ✅ Add logging & crash reporting (Crashlytics)

## 💡 Tips Pengembangan Selanjutnya

### 1. Tambah Firebase
```kotlin
// Add dependency di build.gradle.kts
implementation("com.google.firebase:firebase-auth-ktx")
implementation("com.google.firebase:firebase-database-ktx")
```

### 2. Buat Admin Upload Feature
```kotlin
// New activity untuk upload
class AdminUploadActivity : AppCompatActivity() {
    // Form untuk upload berita/riset/modul
}
```

### 3. Implementasi Real Data
```kotlin
// Replace MockDataManager dengan API calls
class ApiManager {
    fun getNews(): List<News> {
        // Call API endpoint
    }
}
```

### 4. Add Preference/Settings
```kotlin
// Create SettingsDataStore untuk user preferences
val preferences = context.dataStore
```

## ✨ Selamat Mencoba! 🎉

Aplikasi Hadez Academy siap untuk dijalankan dan dikembangkan lebih lanjut.
Jika ada pertanyaan, silahkan hubungi tim development.

---

**Happy Coding! 🚀**
