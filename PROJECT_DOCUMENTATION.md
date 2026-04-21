# 📱 Hadez Academy - Aplikasi Android Trading Academy

## 🎯 Deskripsi Proyek

Hadez Academy adalah aplikasi Android profesional untuk pembelajaran Crypto dan Forex Trading. Aplikasi ini dibangun dengan Kotlin dan Material Design 3 dengan tema ungu dan hitam yang futuristik dan estetis.

## ✨ Fitur Utama

### 1. **Autentikasi & User Management**
- ✅ Login dengan username dan password
- ✅ Registrasi akun baru
- ✅ Lupa password dengan reset code
- ✅ Dual role: Admin dan Member (Premium/Regular)
- ✅ Session management dengan SharedPreferences

### 2. **Dashboard Utama (Main Activity)**
- ✅ Sidebar navigation untuk quick access
- ✅ 8 halaman navigasi utama:
  - 📰 Berita (News)
  - 📊 Riset (Research)
  - 📚 Modul (Modules)
  - 🏆 Kompetisi (Competition)
  - ❓ Soal (Questions)
  - 🎓 Sertifikat (Certificates)
  - ⚙️ Pengaturan (Settings)
  - 👤 Profil (Profile)

### 3. **Fitur Content (News & Research)**
- ✅ Tampilkan daftar berita dengan RecyclerView
- ✅ Tampilkan daftar riset koin/pair
- ✅ Admin dapat mengunggah berita dan riset
- ✅ Mock data untuk demo

### 4. **Modul & Ebook**
- ✅ Daftar modul pembelajaran
- ✅ Pembedaan premium dan regular content
- ✅ Admin dapat mengunggah modul baru
- ✅ Kategori modul (Beginner, Intermediate, Advanced)

### 5. **Profil User**
- ✅ Tampilkan informasi profil
- ✅ Menampilkan role (Admin/Member)
- ✅ Menampilkan membership type (Premium/Regular)
- ✅ Tanggal bergabung
- ✅ Logout functionality

### 6. **UI/UX Design**
- ✅ Tema dark dengan warna dominan ungu (#9C27B0)
- ✅ Smooth animations pada setiap transisi
- ✅ Gradient background futuristik
- ✅ Material Design 3 components
- ✅ Responsive layout dengan ConstraintLayout dan LinearLayout

## 🔐 Akun Demo

### Admin Account
- **Username:** `admin`
- **Password:** `admin`
- **Role:** Admin
- **Fitur:** Dapat mengunggah berita, riset, dan modul

### Member Account
- **Username:** `member`
- **Password:** `member`
- **Role:** Member
- **Type:** Premium
- **Fitur:** Akses semua konten premium

## 📁 Struktur Project

```
app/
├── src/main/
│   ├── AndroidManifest.xml
│   ├── java/com/hadezacademy/
│   │   ├── activities/
│   │   │   ├── SplashActivity.kt
│   │   │   ├── LoginActivity.kt
│   │   │   ├── RegisterActivity.kt
│   │   │   ├── ForgotPasswordActivity.kt
│   │   │   └── MainActivity.kt
│   │   ├── fragments/
│   │   │   ├── NewsFragment.kt
│   │   │   ├── ResearchFragment.kt
│   │   │   ├── ModuleFragment.kt
│   │   │   ├── CompetitionFragment.kt
│   │   │   ├── QuestionsFragment.kt
│   │   │   ├── CertificatesFragment.kt
│   │   │   ├── SettingsFragment.kt
│   │   │   └── ProfileFragment.kt
│   │   ├── adapters/
│   │   │   ├── NewsAdapter.kt
│   │   │   ├── ResearchAdapter.kt
│   │   │   └── ModuleAdapter.kt
│   │   ├── models/
│   │   │   ├── User.kt
│   │   │   ├── News.kt
│   │   │   ├── Research.kt
│   │   │   └── Module.kt
│   │   └── utils/
│   │       ├── AuthManager.kt
│   │       └── MockDataManager.kt
│   └── res/
│       ├── layout/
│       │   ├── activity_splash.xml
│       │   ├── activity_login.xml
│       │   ├── activity_register.xml
│       │   ├── activity_forgot_password.xml
│       │   ├── activity_main.xml
│       │   ├── fragment_news.xml
│       │   ├── fragment_research.xml
│       │   ├── fragment_modules.xml
│       │   ├── fragment_competition.xml
│       │   ├── fragment_questions.xml
│       │   ├── fragment_certificates.xml
│       │   ├── fragment_settings.xml
│       │   ├── fragment_profile.xml
│       │   ├── item_news.xml
│       │   ├── item_research.xml
│       │   └── item_module.xml
│       ├── drawable/
│       │   ├── button_background.xml
│       │   ├── button_state_background.xml
│       │   ├── edit_text_background.xml
│       │   ├── gradient_background.xml
│       │   ├── ic_app_icon.xml
│       │   ├── ic_back.xml
│       │   ├── ic_home.xml
│       │   ├── ic_module.xml
│       │   ├── ic_news.xml
│       │   ├── ic_profile.xml
│       │   ├── ic_research.xml
│       │   └── ic_settings.xml
│       ├── anim/
│       │   ├── button_scale_up.xml
│       │   ├── fade_in_scale.xml
│       │   └── slide_in_right.xml
│       └── values/
│           ├── colors.xml
│           ├── dimens.xml
│           ├── strings.xml
│           └── styles.xml
├── build.gradle.kts
└── proguard-rules.pro
```

## 🛠️ Teknologi yang Digunakan

### Dependencies
- **AndroidX:** Core, AppCompat, Fragment, Lifecycle
- **Material Design 3:** Components dan Theming
- **Kotlin:** Modern Android development language
- **Kotlin Coroutines:** Asynchronous programming (optional untuk future)
- **SharedPreferences + Gson:** Data persistence untuk user authentication

### Gradle Version
- **Gradle:** 8.1.0
- **Kotlin:** 1.9.0
- **Compile SDK:** 34
- **Min SDK:** 24
- **Target SDK:** 34

## 🎨 Design System

### Color Palette
- **Primary Purple:** #9C27B0 (Warna dominan)
- **Dark Purple:** #6A1B9A (Darker variant)
- **Light Purple:** #BA68C8 (Lighter variant)
- **Background Dark:** #0F0F1E
- **Secondary Dark:** #1A1A2E
- **Accent Cyan:** #00BCD4 (Highlight color)

### Typography
- **Heading 1 (XXL):** 32sp, Bold
- **Heading 2 (XL):** 24sp, Bold
- **Body (Medium):** 16sp, Regular
- **Caption (Small):** 12-14sp, Regular
- **Hint Text:** 14sp, Italic, Gray

### Spacing System
- **XXSmall:** 2dp
- **XSmall:** 4dp
- **Small:** 8dp
- **Medium:** 16dp
- **Large:** 24dp
- **XLarge:** 32dp

### Corner Radius
- **Small:** 4dp
- **Medium:** 8dp
- **Large:** 16dp
- **XLarge:** 24dp

## 🚀 Cara Menggunakan

### Setup Project
1. Clone atau buka project di Android Studio
2. Pastikan Android SDK versi 34 sudah terinstall
3. Sync gradle files
4. Run aplikasi di emulator atau device

### Build & Run
```bash
# Build release
./gradlew assembleRelease

# Build debug
./gradlew assembleDebug

# Run di emulator/device
./gradlew installDebug
./gradlew runDebugTests
```

### Login & Testing
1. **Splash Screen:** Tunggu 2 detik untuk auto-navigate
2. **Login Page:** Gunakan akun demo (lihat section Akun Demo)
3. **Admin Features:** Jika login sebagai admin, tombol upload akan terlihat
4. **Navigation:** Gunakan sidebar untuk berpindah antar halaman

## 📱 User Flow

```
┌─────────────────┐
│  Splash Screen  │
└────────┬────────┘
         │ (2 detik)
         ▼
┌──────────────────┐
│  Check Login     │
└────┬─────────────┘
     │
  Logoff?────────────┐
     │               │
     ▼               │
┌───────────┐        │
│Login Page │◄───────┤
├───────────┤        │
│ - Login   │        │
│ - Register│        │
│ - Forgot? │        │
└────┬──────┘        │
     │               │
  Success?           │
     │               │
     ▼               │
┌──────────────────┐ │
│  Main Activity   │ │
├──────────────────┤ │
│ Sidebar:         │ │
│ - News           │ │
│ - Research       │ │
│ - Modules        │ │
│ - Competition    │ │
│ - Questions      │ │
│ - Certificates   │ │
│ - Settings       │ │
│ - Profile        │ │
│ - Logout ────────┼─┘
└──────────────────┘
```

## 🔄 Data Flow

### Authentication Flow
1. User input username & password
2. AuthManager.login() validate credentials
3. Mock check: admin/admin atau member/member
4. Save user data ke SharedPreferences dengan Gson
5. Update login status dan navigate ke MainActivity

### Content Display Flow
1. Fragment load dari activity
2. Request data dari MockDataManager
3. Adapter bind data ke RecyclerView
4. UI render dengan smooth animation

## 🎯 Features Detail

### 1. Splash Screen
- Logo dan branding Hadez Academy
- Auto-navigate setelah 2 detik
- Check session user

### 2. Login Screen
- Input username dan password
- Tombol "Lupa Password"
- Link ke halaman Register
- Validasi input
- Material Design TextInputLayout

### 3. Register Screen
- Input nama lengkap, email, username, password
- Confirm password validation
- Minimum password length (6 chars)
- Duplicate username check
- Default role: Member (Regular)

### 4. Forgot Password Screen
- Input email
- Generate reset code (mock)
- Navigate kembali ke login

### 5. Main Activity
- Sidebar navigation dengan 8 menu
- Fragment container untuk konten utama
- Profile info di header
- Logout button
- Smooth fragment transitions

### 6. News Fragment
- RecyclerView daftar berita
- Mock data dengan 3 sampel berita
- Display: judul, konten preview, author, tanggal
- Admin button untuk add news (hidden untuk member)
- Fade-in-scale animation saat load

### 7. Research Fragment
- RecyclerView daftar riset
- Mock data dengan koin/pair (BTC, ETH)
- Display: judul, koin name & symbol, analysis, author
- Chip untuk menampilkan coin & analysis type
- Smooth animation

### 8. Module Fragment
- RecyclerView daftar modul
- Kategori: Beginner, Intermediate, Advanced
- Premium indicator untuk modul premium
- Display: judul, deskripsi, author, kategori
- Admin upload button (hidden untuk member)

### 9. Profile Fragment
- Display user info
- Role chip (Admin/Member)
- Membership type (Premium/Regular) untuk member
- Member since date
- Logout button

### 10. Other Fragments
- Competition, Questions, Certificates, Settings
- Placeholder untuk pengembangan lebih lanjut
- Basic layout dengan header

## 🔒 Security Notes

### Current Implementation
- SharedPreferences dengan enkripsi default (MODE_PRIVATE)
- Gson untuk serialisasi/deserialisasi object
- Mock authentication (untuk demo)

### Production Recommendations
- Gunakan encrypted SharedPreferences
- Implementasi JWT token untuk API communication
- Add SSL pinning untuk API calls
- Use ProGuard/R8 untuk obfuscation
- Implement biometric authentication

## 🐛 Testing Checklist

- [x] Splash screen display dan navigate correctly
- [x] Login dengan akun admin berhasil
- [x] Login dengan akun member berhasil
- [x] Login gagal dengan password salah
- [x] Register akun baru
- [x] Forgot password flow
- [x] Navigation antar fragment lancar
- [x] Logout kembali ke login screen
- [x] Admin melihat upload button
- [x] Member tidak melihat upload button
- [x] Profile tampilkan info user correct
- [x] RecyclerView display content correct
- [x] Animations smooth dan lancar
- [x] Gradient background display correct
- [x] Text colors dan styling proper

## 📝 Future Enhancements

1. **Backend Integration**
   - Connect ke REST API
   - Real-time data sync
   - Cloud storage untuk content

2. **Advanced Features**
   - User profile avatar upload
   - Comments & discussions
   - Notifications system
   - Search & filter functionality
   - Favorites & bookmarks

3. **Admin Panel**
   - Content management dashboard
   - Analytics & statistics
   - User management
   - Reports generation

4. **Gamification**
   - Points system
   - Leaderboard
   - Badges & achievements
   - Progress tracking

5. **Offline Support**
   - Local database (Room)
   - Sync when online
   - Cache management

6. **Performance**
   - Image lazy loading
   - Pagination untuk content
   - Optimized animations
   - Memory management

## 👨‍💻 Developer Notes

### Kotlin Best Practices
- ✅ Use data classes untuk models
- ✅ Use sealed classes untuk result handling
- ✅ Use extension functions
- ✅ Null safety dengan nullable types
- ✅ Proper naming conventions

### Android Architecture
- ✅ Fragment-based architecture
- ✅ Separation of concerns
- ✅ View binding (findViewById)
- ✅ SharedPreferences untuk persistence

### Code Organization
```
models/     - Data classes
utils/      - AuthManager, MockDataManager
adapters/   - RecyclerView adapters
fragments/  - UI fragments
activities/ - Activities
res/        - Resources (layout, drawable, anim, values)
```

## 📞 Support & Contact

Untuk pertanyaan atau feedback tentang Hadez Academy, silakan hubungi tim development.

---

**Version:** 1.0.0  
**Last Updated:** April 2026  
**Made with ❤️ for Trading Community**
