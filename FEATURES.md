# Hadez Academy - Dokumentasi Fitur Lengkap

## 🎯 Gambaran Umum Aplikasi
Hadez Academy adalah platform pembelajaran trading cryptocurrency dan forex dengan antarmuka modern, futuristis, dan menarik menggunakan Kotlin untuk Android.

## 👥 Role & Akses

### Admin
- **Username**: admin
- **Password**: admin
- **Akses**:
  - Melihat semua konten
  - Upload berita (fitur akan dikembangkan)
  - Upload riset koin/pair (fitur akan dikembangkan)
  - Upload modul (fitur akan dikembangkan)
  - Akses ke semua fitur

### Member (Premium)
- **Username**: member
- **Password**: member
- **Type**: Premium
- **Akses**:
  - Melihat semua konten premium dan regular
  - Melihat modul premium
  - Akses semua fitur pembelajaran

## 📱 Halaman-Halaman Utama

### 1. Splash Screen
- Ditampilkan selama 2 detik saat aplikasi dibuka
- Mengecek status login pengguna
- Redirect ke Login atau Main Activity

### 2. Login Screen
- Authentic login dengan username dan password
- Field: Username dan Password
- Tombol: Login, Forgot Password, Register
- Design: Gradient background dengan ungu dan hitam
- Animasi smooth pada input fields

### 3. Register Screen
- Pendaftaran akun baru
- Fields:
  - Nama Lengkap
  - Email
  - Username
  - Password
  - Konfirmasi Password
- Validasi:
  - Password minimal 6 karakter
  - Password dan konfirmasi harus sama
  - Semua field harus diisi
- Default role: Member (Regular)

### 4. Forgot Password Screen
- Form untuk reset password
- Input: Email
- Tombol: Kirim Kode
- Mock functionality (bisa dikembangkan dengan backend)

### 5. Main Activity (Home)
- **Sidebar Navigation**:
  - News (Berita)
  - Research (Riset)
  - Modules (Modul)
  - Competition (Kompetisi)
  - Questions (Soal)
  - Certificates (Sertifikat)
  - Settings (Setelan)
  - Profile (Profil)
  - Logout

- **Fragment Area**: Menampilkan konten sesuai pilihan menu

### 6. News Fragment
- Menampilkan daftar berita dan artikel
- Setiap item menampilkan:
  - Judul
  - Konten preview
  - Author
  - Tanggal
- List animation dengan fade in scale
- Admin bisa upload (fitur dikembangkan)

### 7. Research Fragment
- Menampilkan daftar riset koin/pair
- Setiap item menampilkan:
  - Judul
  - Nama Koin & Symbol
  - Analisis (Bullish/Neutral/Bearish)
  - Konten preview
  - Author
  - Tanggal
- Chip untuk menampilkan analisis

### 8. Modules Fragment
- Menampilkan daftar modul dan ebook
- Setiap item menampilkan:
  - Judul
  - Deskripsi
  - Kategori (Beginner/Intermediate/Advanced)
  - Badge PREMIUM jika modul premium
  - Author
- Admin bisa upload (fitur dikembangkan)

### 9. Profile Fragment
- Menampilkan profil pengguna:
  - Nama lengkap
  - Username
  - Email
  - Role (Admin/Member)
  - Member Type (Premium/Regular) - hanya untuk member
- Card design dengan tema ungu
- Tombol Edit Profil

### 10. Settings Fragment
- Pengaturan akun:
  - Ubah Password
  - Verifikasi Email
- Pengaturan notifikasi:
  - Push Notifications toggle
- Tentang aplikasi:
  - Versi aplikasi

### 11. Competition Fragment
- Coming soon message
- Placeholder untuk fitur kompetisi

### 12. Questions Fragment
- Coming soon message
- Placeholder untuk fitur soal

### 13. Certificates Fragment
- Coming soon message
- Placeholder untuk fitur sertifikat

## 🎨 Design & UI

### Palet Warna
- **Primary Purple**: #9C27B0
- **Primary Purple Dark**: #6A1B9A
- **Primary Purple Light**: #BA68C8
- **Dark Background**: #0F0F1E
- **Dark Background Secondary**: #1A1A2E
- **Dark Card**: #2D2D44
- **Accent Cyan**: #00BCD4
- **Accent Pink**: #FF1493
- **Accent Yellow**: #FFD600
- **Text White**: #FFFFFF
- **Text Light**: #E0E0E0
- **Text Secondary**: #A0A0A0

### Komponen UI
- **MaterialButton**: Untuk semua tombol dengan border radius besar
- **TextInputLayout**: Untuk semua input fields dengan border ungu
- **MaterialCard**: Untuk setiap item list dengan elevasi
- **Chip**: Untuk badge dan kategori
- **RecyclerView**: Untuk menampilkan list

### Animasi
- **Button Scale Up**: Saat button diklik
- **Fade In Scale**: Ketika item list muncul
- **Slide In Right**: Untuk transisi fragment
- Duration: 300-500ms dengan timing smooth

## 📊 Data Structure

### User Model
```kotlin
data class User(
    val id: String,
    val username: String,
    val email: String,
    val fullName: String,
    val role: String, // "admin" atau "member"
    val memberType: String, // "premium" atau "regular"
    val profileImage: String,
    val createdAt: Long
)
```

### News Model
```kotlin
data class News(
    val id: String,
    val title: String,
    val content: String,
    val imageUrl: String,
    val author: String,
    val createdAt: Long,
    val updatedAt: Long,
    val category: String
)
```

### Research Model
```kotlin
data class Research(
    val id: String,
    val title: String,
    val coinName: String,
    val coinSymbol: String,
    val content: String,
    val imageUrl: String,
    val author: String,
    val createdAt: Long,
    val updatedAt: Long,
    val analysis: String
)
```

### Module Model
```kotlin
data class Module(
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val author: String,
    val fileUrl: String,
    val createdAt: Long,
    val updatedAt: Long,
    val category: String,
    val isPremium: Boolean
)
```

## 🔐 Authentication

### Mock Authentication
- Saat ini menggunakan SharedPreferences untuk menyimpan data user
- Username dan password di-hardcode untuk demo:
  - Admin: admin / admin
  - Member: member / member
- Password disimpan dalam SharedPreferences (untuk demo saja, bukan production-ready)

### Untuk Production
- Integrasikan dengan Firebase Authentication atau backend API
- Gunakan token-based authentication
- Hash password dengan algoritma yang aman

## 🛠️ Teknologi & Dependencies

### AndroidX
- androidx.core:core-ktx
- androidx.appcompat:appcompat
- androidx.constraintlayout:constraintlayout
- androidx.fragment:fragment-ktx
- androidx.lifecycle:lifecycle-viewmodel-ktx

### Material Design
- com.google.android.material:material

### JSON
- com.google.code.gson:gson

### Target
- Min SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Kotlin: 1.9.10

## 📋 File Structure

```
hadez-academy/
├── app/
│   ├── src/main/
│   │   ├── java/com/hadezacademy/
│   │   │   ├── activities/
│   │   │   │   ├── SplashActivity.kt
│   │   │   │   ├── LoginActivity.kt
│   │   │   │   ├── RegisterActivity.kt
│   │   │   │   ├── ForgotPasswordActivity.kt
│   │   │   │   └── MainActivity.kt
│   │   │   ├── fragments/
│   │   │   │   ├── NewsFragment.kt
│   │   │   │   ├── ResearchFragment.kt
│   │   │   │   ├── ModuleFragment.kt
│   │   │   │   ├── ProfileFragment.kt
│   │   │   │   ├── SettingsFragment.kt
│   │   │   │   ├── CompetitionFragment.kt
│   │   │   │   ├── QuestionsFragment.kt
│   │   │   │   └── CertificatesFragment.kt
│   │   │   ├── adapters/
│   │   │   │   ├── NewsAdapter.kt
│   │   │   │   ├── ResearchAdapter.kt
│   │   │   │   └── ModuleAdapter.kt
│   │   │   ├── models/
│   │   │   │   ├── User.kt
│   │   │   │   ├── News.kt
│   │   │   │   ├── Research.kt
│   │   │   │   └── Module.kt
│   │   │   └── utils/
│   │   │       ├── AuthManager.kt
│   │   │       └── MockDataManager.kt
│   │   └── res/
│   │       ├── layout/
│   │       ├── drawable/
│   │       ├── anim/
│   │       └── values/
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## ✅ Testing Checklist

- [ ] Splash screen muncul 2 detik
- [ ] Login dengan admin/admin berhasil
- [ ] Login dengan member/member berhasil
- [ ] Login dengan user/pass salah gagal
- [ ] Register akun baru berhasil
- [ ] Password validation bekerja
- [ ] Forgot password dapat input email
- [ ] Sidebar navigation merespons dengan smooth
- [ ] News fragment menampilkan list
- [ ] Research fragment menampilkan list dengan analisis
- [ ] Module fragment menampilkan list dengan kategori
- [ ] Profile fragment menampilkan info user dengan role
- [ ] Settings fragment menampilkan opsi
- [ ] Logout berfungsi dengan baik
- [ ] Animasi smooth di semua transisi
- [ ] UI responsif di berbagai ukuran device

## 🚀 Deployment

### Build APK
```bash
./gradlew assembleRelease
```

### Build AAB (untuk Google Play)
```bash
./gradlew bundleRelease
```

### Output
- APK: `app/build/outputs/apk/release/app-release.apk`
- AAB: `app/build/outputs/bundle/release/app-release.aab`

## 📝 Catatan Penting

1. **Mock Data**: Semua data saat ini adalah mock data dari MockDataManager
2. **Authentication**: Menggunakan SharedPreferences (tidak aman untuk production)
3. **No Real Backend**: Aplikasi tidak terhubung ke backend API
4. **Hardcoded Accounts**: User credentials di-hardcode untuk demo

## 🔮 Feature untuk Development Selanjutnya

1. **Backend API Integration**
   - User registration & authentication
   - CRUD operations untuk news, research, modules

2. **Firebase Integration**
   - Real-time database
   - Cloud storage untuk upload file
   - Push notifications

3. **Admin Features**
   - Upload berita, riset, modul
   - Edit dan delete konten
   - User management

4. **Competition Feature**
   - Trading competition leaderboard
   - Prize management

5. **Quiz Feature**
   - Quiz system
   - Score tracking

6. **Certificate Feature**
   - Certificate generation
   - Download & share

7. **Advanced Features**
   - Real-time notifications
   - Video tutorials
   - Live trading charts
   - User messaging

## 👨‍💻 Development Guidelines

1. Selalu menggunakan Kotlin untuk new code
2. Follow Material Design principles
3. Gunakan androidx libraries
4. Buat unit tests untuk business logic
5. Dokumentasikan fitur baru
6. Commit dengan pesan yang jelas

---

**Developed with ❤️ for Hadez Academy**
