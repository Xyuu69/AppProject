# Hadez Academy Android App
# Development Instructions

## Persyaratan
- Android Studio Flamingo atau lebih baru
- JDK 11 atau lebih baru
- Android SDK API 34
- Kotlin 1.9.10

## Setup Awal
1. Clone repository atau buka folder project
2. Buka Android Studio
3. File > Open > pilih folder project
4. Tunggu sampai gradle sync selesai

## Menjalankan Aplikasi
1. Hubungkan Android device atau buka emulator
2. Click "Run" atau tekan Shift+F10
3. Pilih target device

## Test Accounts
- **Admin**: username: admin, password: admin
- **Member**: username: member, password: member

## Feature yang Sudah Diimplementasikan
✅ Authentication (Login, Register, Forgot Password)
✅ Sidebar Navigation
✅ Role-Based UI
✅ News Listing
✅ Research Listing
✅ Module Listing
✅ Profile Page
✅ Settings Page
✅ Smooth Animations
✅ Gradient Backgrounds
✅ Material Design 3

## Feature untuk Development Selanjutnya
- [ ] Admin Upload Berita
- [ ] Admin Upload Research
- [ ] Admin Upload Modul
- [ ] Fitur Kompetisi
- [ ] Fitur Soal
- [ ] Fitur Sertifikat
- [ ] Backend API Integration
- [ ] Firebase Authentication
- [ ] Real Database

## Struktur Folder
- `app/src/main/java/com/hadezacademy/` - Kotlin Source Files
- `app/src/main/res/` - Resource Files (Layouts, Drawables, etc)
- `app/src/main/AndroidManifest.xml` - App Manifest

## Build & Run Commands
```bash
# Build APK
./gradlew build

# Run on device/emulator
./gradlew installDebug

# Clean build
./gradlew clean
```

## Important Notes
- Semua data saat ini disimpan di SharedPreferences (mock)
- UI sudah responsive dan mendukung berbagai ukuran device
- Animasi smooth di semua transisi
- Warna scheme bisa diubah di colors.xml

## Support
Untuk pertanyaan atau feedback, hubungi tim development.
