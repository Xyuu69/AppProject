# 🚀 PUSH TO GITHUB - STEP BY STEP GUIDE

## 📋 Instruksi Lengkap untuk Push Hadez Academy ke GitHub

Ikuti langkah-langkah berikut untuk push project ke GitHub dengan GitHub Actions otomatis build.

---

## 🎯 Apa yang akan terjadi:

1. ✅ Project di-upload ke GitHub
2. ✅ GitHub Actions otomatis build APK
3. ✅ APK ready untuk di-download
4. ✅ Share repository link untuk preview

---

## 📝 STEP-BY-STEP

### STEP 1: Buat GitHub Repository

1. **Buka** https://github.com/new (login terlebih dahulu)
2. **Isi form:**
   - **Repository name:** `hadez-academy`
   - **Description:** `Aplikasi Android Trading Academy dengan Kotlin`
   - **Visibility:** Public (agar bisa di-download semua orang)
   - Uncheck "Initialize with README"
3. **Click "Create repository"**

### STEP 2: Buka PowerShell di Project Folder

```
Windows:
1. Buka folder "d:\Visual Code Project\app android hadez"
2. Right-click → "Open PowerShell here" (atau Shift+Right-click)

Mac/Linux:
1. Terminal → cd "d:\Visual Code Project\app android hadez"
```

### STEP 3: Setup Git & Push ke GitHub

Copas perintah di bawah satu-per-satu di PowerShell:

```powershell
# 1. Initialize git (jika belum)
git init

# 2. Configure git (first time only)
git config --global user.name "Nama Anda"
git config --global user.email "email@example.com"

# 3. Add semua files
git add .

# 4. Commit pertama
git commit -m "Initial commit: Hadez Academy v1.0.0 - Production Ready"

# 5. Rename branch ke main
git branch -M main

# 6. Add remote (GANTI YOUR-USERNAME dengan username GitHub Anda)
git remote add origin https://github.com/YOUR-USERNAME/hadez-academy.git

# 7. Push ke GitHub
git push -u origin main
```

### STEP 4: Verify di GitHub

1. **Buka** https://github.com/YOUR-USERNAME/hadez-academy
2. **Verify files sudah ter-upload:**
   - ✅ app/ folder
   - ✅ build.gradle.kts
   - ✅ .github/workflows/android-build.yml
   - ✅ .gitignore
   - ✅ README_GITHUB.md

### STEP 5: Check GitHub Actions Build

1. **Click "Actions" tab** di GitHub
2. **Lihat workflow "Android Build & Release"**
3. **Tunggu sampai status ✅ (hijau)**
   - Biasanya butuh 3-5 menit
4. **Lihat build output**

### STEP 6: Download APK

**Option A: Dari Actions**
1. Click workflow run (yang paling baru)
2. Scroll ke "Artifacts" section
3. Download "hadez-academy-debug"

**Option B: Dari Releases**
1. Click "Releases" tab
2. Click release terbaru
3. Download APK file

### STEP 7: Share Repository

Share link ke orang lain:
```
https://github.com/YOUR-USERNAME/hadez-academy
```

Mereka bisa:
- ✅ Download APK dari Actions
- ✅ Clone & build dari source
- ✅ Lihat documentation
- ✅ Star repository

---

## 🔧 Jika Ada Error

### Error: "Permission denied"

**Solution:**
```powershell
# Setup SSH key (recommended)
# Atau gunakan personal access token

# Cek connection
git remote -v

# Update URL jika perlu
git remote set-url origin https://YOUR-USERNAME@github.com/YOUR-USERNAME/hadez-academy.git
```

### Error: "fatal: not a git repository"

**Solution:**
```powershell
# Pastikan di folder yang benar
cd "d:\Visual Code Project\app android hadez"

# Initialize ulang
git init
```

### Build Failed di GitHub Actions

**Solution:**
```powershell
# Local: Test build terlebih dahulu
./gradlew clean
./gradlew build

# Jika success, push lagi
git push origin main
```

---

## 📊 Contoh Output yang Benar

Setelah push, akan terlihat:
```
Enumerating objects: 150, done.
Counting objects: 100% (150/150), done.
Delta compression using up to 8 threads
Compressing objects: 100% (120/120), done.
Writing objects: 100% (150/150), 2.50 MiB | 500.00 KiB/s, done.
Total 150 (delta 50), reused 0 (delta 0)
remote: Resolving deltas: 100% (50/50), done.
To https://github.com/YOUR-USERNAME/hadez-academy.git
 * [new branch]      main -> main
branch 'main' set up to track 'origin/main'.
```

---

## ✅ Final Checklist

- [ ] Buat GitHub repository
- [ ] Setup git di local folder
- [ ] Add & commit files
- [ ] Push ke GitHub
- [ ] Verify files di GitHub
- [ ] Check Actions workflow
- [ ] Download APK dari Actions
- [ ] Test APK di device/emulator
- [ ] Share repository link

---

## 🎉 Setelah Push

### APK Downloads

Users bisa download APK dari:
1. **GitHub Actions** → Download artifact
2. **GitHub Releases** → Download dari Releases
3. **Direct APK link** (jika ada)

### Documentation

Share links ini:
- 📖 **Documentation**: `https://github.com/YOUR-USERNAME/hadez-academy#readme`
- 📥 **Download APK**: `https://github.com/YOUR-USERNAME/hadez-academy/actions`
- 🚀 **Setup Guide**: `https://github.com/YOUR-USERNAME/hadez-academy/blob/main/GITHUB_SETUP_GUIDE.md`

### Test Credentials

Share dengan users:
```
Admin Account:
  Username: admin
  Password: admin

Member Account:
  Username: member
  Password: member
```

---

## 📱 Installation untuk Users

Instruksikan users untuk:

1. **Download APK**
   ```
   Buka: https://github.com/YOUR-USERNAME/hadez-academy/actions
   Click workflow run terbaru
   Download "hadez-academy-debug"
   ```

2. **Install APK**
   ```
   Buka APK file
   Tap "Install"
   Tunggu selesai
   ```

3. **Login & Test**
   ```
   Login dengan admin/admin atau member/member
   Explore aplikasi!
   ```

---

## 🔄 Update Repository

Setelah push pertama, untuk update:

```powershell
# Make changes di local
# Edit atau tambah files

# Stage changes
git add .

# Commit
git commit -m "Deskripsi perubahan"

# Push
git push origin main
```

GitHub Actions akan otomatis build ulang!

---

## 📚 Reference Links

- GitHub Setup: https://docs.github.com/en/repositories/creating-and-managing-repositories
- GitHub Actions: https://docs.github.com/en/actions/quickstart
- Git Tutorial: https://git-scm.com/book/en/v2
- Markdown Guide: https://www.markdownguide.org/

---

## ❓ FAQ

**Q: Apakah perlu membayar untuk GitHub?**  
A: Tidak! GitHub Actions gratis untuk public repositories.

**Q: Berapa lama build takes?**  
A: Biasanya 3-5 menit per build.

**Q: Bisa private repository?**  
A: Ya, tapi actions gratis hanya untuk public.

**Q: Bagaimana kalau ada error dalam build?**  
A: Check Actions logs untuk see error details.

**Q: Bisa customize workflow?**  
A: Ya! Edit `.github/workflows/android-build.yml`

---

## 🎯 Next Steps

1. Follow steps di atas untuk push
2. Share repository link
3. Users bisa download APK
4. Update documentation
5. Add new features & push lagi

---

**Happy Coding! 🚀**

**Hadez Academy on GitHub is Ready! 🎉**
