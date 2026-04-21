# Project Information
Hadez Academy - Trading Academy

## Deskripsi
Hadez Academy adalah aplikasi Android native yang dibangun dengan Kotlin untuk platform pembelajaran trading cryptocurrency dan forex. Aplikasi ini dirancang dengan antarmuka modern yang futuristis dengan warna dominan ungu dan hitam.

## Fitur Utama
- **Authentication System**: Login, Register, Forgot Password dengan mock authentication
- **Role-Based Access**: Admin dan Member (dengan tipe Premium/Regular)
- **Sidebar Navigation**: Navigasi cepat ke berbagai halaman
- **Content Management**: 
  - Berita & Artikel
  - Riset Koin/Pair
  - Modul & Ebook
  - Kompetisi (coming soon)
  - Soal (coming soon)
  - Sertifikat (coming soon)
- **User Profile**: Menampilkan informasi pengguna sesuai dengan role
- **Settings Page**: Pengaturan aplikasi

## Test Accounts
### Admin Account
- Username: `admin`
- Password: `admin`
- Role: Admin
- Akses: Dapat upload berita dan riset koin

### Member Account
- Username: `member`
- Password: `member`
- Role: Member
- Type: Premium
- Akses: Akses semua konten

## Teknologi
- **Language**: Kotlin
- **Framework**: AndroidX
- **UI Components**: Material Design 3
- **Data Storage**: SharedPreferences (untuk demo)
- **JSON**: Gson

## Struktur Project
```
app/
├── src/main/
│   ├── java/com/hadezacademy/
│   │   ├── activities/          # Activities
│   │   ├── fragments/           # Fragments
│   │   ├── adapters/            # RecyclerView Adapters
│   │   ├── models/              # Data Models
│   │   └── utils/               # Utility Classes
│   └── res/
│       ├── layout/              # XML Layouts
│       ├── drawable/            # Drawable Resources
│       ├── anim/                # Animation Resources
│       └── values/              # Color, String, Dimension Resources
```

## Cara Menjalankan
1. Buka project di Android Studio
2. Sync gradle files
3. Run aplikasi di emulator atau device Android
4. Login menggunakan test account

## Fitur Animasi
- Smooth button animations
- Fade in scale transitions
- Slide in transitions untuk fragments
- Scale animations pada item list

## Tema Warna
- **Primary Purple**: #9C27B0
- **Dark Background**: #0F0F1E
- **Dark Card**: #2D2D44
- **Accent Cyan**: #00BCD4
- **Text White**: #FFFFFF

## Notes untuk Development
- Aplikasi saat ini menggunakan mock data
- Authentication menggunakan SharedPreferences (untuk production gunakan Firebase atau backend API)
- Admin fitur upload belum diimplementasikan (dapat ditambahkan kemudian)
- Beberapa fitur (Kompetisi, Soal, Sertifikat) masih dalam pengembangan

## Author
Hadez Academy Development Team
