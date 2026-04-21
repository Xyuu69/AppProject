# 📱 Hadez Academy - Android Trading Academy

![Android](https://img.shields.io/badge/Android-7.0+-green?logo=android)
![Kotlin](https://img.shields.io/badge/Kotlin-1.9.0-purple?logo=kotlin)
![API](https://img.shields.io/badge/API-24%2B-blue)
![License](https://img.shields.io/badge/License-MIT-green)

Aplikasi Android profesional untuk pembelajaran **Trading Cryptocurrency & Forex** dengan tema modern, animations yang smooth, dan user interface yang estetis.

## 🎯 Fitur Utama

### 🔐 Authentication
- ✅ Login dengan username & password
- ✅ Register akun baru
- ✅ Forgot password dengan reset code
- ✅ Dual role: Admin dan Member (Premium/Regular)
- ✅ Session management dengan SharedPreferences

### 📰 Berita (News)
- ✅ Tampilkan daftar berita
- ✅ Admin dapat upload berita baru
- ✅ Display: judul, konten, author, tanggal
- ✅ Smooth fade-in animation

### 📊 Riset (Research)
- ✅ Analisis koin/pair cryptocurrency
- ✅ Admin dapat upload riset baru
- ✅ Chip untuk coin name, symbol, analysis type
- ✅ Detailed information display

### 📚 Modul (Modules)
- ✅ Daftar modul pembelajaran
- ✅ Kategori: Beginner, Intermediate, Advanced
- ✅ Premium vs Regular content
- ✅ Admin dapat upload modul baru

### 👤 Profile & Navigation
- ✅ User profile dengan role display
- ✅ Membership type (Premium/Regular)
- ✅ Sidebar navigation ke 8 halaman
- ✅ Smooth fragment transitions

## 📥 Instalasi

### Dari GitHub Releases

1. **Download APK** dari [Releases](../../releases)
   - `hadez-academy-debug.apk` - Untuk testing
   - `hadez-academy-release.apk` - Production version

2. **Install di Device/Emulator**
   ```bash
   adb install app-debug.apk
   ```

3. **Atau Manual**
   - Copy APK ke device
   - Buka dengan file manager
   - Tap untuk install

### Dari Source Code

1. **Clone Repository**
   ```bash
   git clone https://github.com/your-username/hadez-academy.git
   cd hadez-academy
   ```

2. **Buka di Android Studio**
   ```
   File → Open → Select Project
   ```

3. **Sync Gradle**
   - Tunggu gradle sync selesai

4. **Run Aplikasi**
   ```bash
   Shift + F10 (atau click Run button)
   ```

## 🔐 Test Credentials

### Admin Account
```
Username: admin
Password: admin

Role: Admin
✅ View News & Upload
✅ View Research & Upload  
✅ View Modules & Upload
```

### Member Account
```
Username: member
Password: member

Role: Member (Premium)
✅ View News & Research & Modules
❌ Cannot Upload Content
```

## 🎨 Design System

### Colors
- **Primary Purple**: `#9C27B0`
- **Dark Background**: `#0F0F1E`
- **Accent Cyan**: `#00BCD4`

### Animations
- 🎬 Button scale on click
- 🎬 Fade-in-scale saat item load
- 🎬 Smooth fragment transitions

## 📱 Screenshots

### Login Screen
- Beautiful gradient background
- Modern input fields
- Register & forgot password options

### Main Dashboard
- Sidebar navigation
- 8 menu items untuk berbagai halaman
- Profile header dengan user info

### Content Pages
- RecyclerView untuk list content
- Smooth animations
- Admin upload buttons (jika admin)

## 🛠️ Tech Stack

### Language
- **Kotlin** 1.9.0 - Modern Android development

### Framework
- **Android Framework** - Core Android
- **Material Design 3** - Modern UI components

### Libraries
- AndroidX (Core, AppCompat, Fragment)
- Material Components
- Gson - JSON serialization
- SharedPreferences - Data persistence

### Build
- **Gradle** 8.1.0
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)

## 📂 Project Structure

```
hadez-academy/
├── app/
│   ├── src/main/
│   │   ├── java/com/hadezacademy/
│   │   │   ├── activities/          (5 files)
│   │   │   ├── fragments/           (8 files)
│   │   │   ├── adapters/            (3 files)
│   │   │   ├── models/              (4 files)
│   │   │   └── utils/               (2 files)
│   │   └── res/
│   │       ├── layout/              (16 files)
│   │       ├── drawable/            (13 files)
│   │       ├── anim/                (3 files)
│   │       └── values/              (4 files)
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── .github/
│   └── workflows/
│       └── android-build.yml        (CI/CD)
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## 🚀 Build Status

[![Android Build](https://github.com/your-username/hadez-academy/actions/workflows/android-build.yml/badge.svg)](https://github.com/your-username/hadez-academy/actions)

### Automated Build
- ✅ Builds on push to main/develop
- ✅ Automatic APK generation
- ✅ Artifacts available for download
- ✅ PR comments with build info

## 📖 Documentation

- [PROJECT_DOCUMENTATION.md](docs/PROJECT_DOCUMENTATION.md) - Detailed documentation
- [QUICK_START.md](docs/QUICK_START.md) - Quick setup guide
- [COMPLETION_SUMMARY.md](docs/COMPLETION_SUMMARY.md) - Implementation checklist

## 🤝 Contributing

Contributions are welcome! 

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## 📋 Future Enhancements

- [ ] Backend API integration
- [ ] Real-time notifications
- [ ] User profile avatar upload
- [ ] Comments & discussions
- [ ] Search functionality
- [ ] Local database (Room)
- [ ] Admin analytics dashboard
- [ ] Gamification system
- [ ] Offline support
- [ ] Multi-language support

## 🔒 Security

### Current
- Mock authentication for demo
- SharedPreferences session storage
- Gson serialization

### Recommendations
- Implement backend authentication
- Use encrypted SharedPreferences
- Add JWT token support
- SSL pinning for API calls

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👨‍💻 Author

Developed with ❤️ for the Trading Community

## 📞 Support

Untuk questions atau issues, silakan buat [GitHub Issue](../../issues)

---

### 🌟 Jika project ini helpful, jangan lupa star! ⭐

**Version**: 1.0.0  
**Last Updated**: April 2026  
**Status**: Production Ready ✅
