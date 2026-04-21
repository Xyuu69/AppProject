# 📤 GitHub Setup & Push Guide - Hadez Academy

## 🎯 Tujuan

Setup project Hadez Academy di GitHub dengan:
- ✅ Automated build via GitHub Actions
- ✅ Auto APK generation
- ✅ Download artifacts
- ✅ Release management

---

## 📋 Prerequisites

Sebelum memulai, pastikan Anda memiliki:
- ✅ GitHub account (gratis di https://github.com)
- ✅ Git installed di computer (https://git-scm.com)
- ✅ Project folder terbuka di terminal

---

## 🚀 Step-by-Step Setup

### Step 1: Create GitHub Repository

1. **Buka GitHub** → https://github.com/new
2. **Isi Form:**
   - Repository name: `hadez-academy`
   - Description: `Aplikasi Android Trading Academy dengan Kotlin`
   - Public atau Private (pilih sesuai preferensi)
   - Jangan centang "Initialize with README" (kita sudah punya)
3. **Click "Create Repository"**

### Step 2: Setup Local Git

Buka PowerShell/Terminal di folder project:

```powershell
# Navigate ke project folder
cd "d:\Visual Code Project\app android hadez"

# Initialize git repository
git init

# Configure git (jika belum pernah)
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"

# Add all files
git add .

# Initial commit
git commit -m "Initial commit: Hadez Academy v1.0.0"

# Add remote repository (ganti YOUR-USERNAME)
git remote add origin https://github.com/YOUR-USERNAME/hadez-academy.git

# Verify remote
git remote -v
# Output:
# origin  https://github.com/YOUR-USERNAME/hadez-academy.git (fetch)
# origin  https://github.com/YOUR-USERNAME/hadez-academy.git (push)

# Push to GitHub (main branch)
git branch -M main
git push -u origin main
```

### Step 3: Verify Setup

1. **Buka GitHub** → https://github.com/YOUR-USERNAME/hadez-academy
2. **Check apakah files sudah ter-upload:**
   - ✅ app/ folder
   - ✅ build.gradle.kts
   - ✅ settings.gradle.kts
   - ✅ .github/workflows/android-build.yml
   - ✅ .gitignore
   - ✅ README_GITHUB.md

### Step 4: Setup GitHub Actions

**GitHub Actions sudah ter-setup otomatis** di `.github/workflows/android-build.yml`

Untuk verify:
1. **Buka repository** di GitHub
2. **Click "Actions" tab**
3. **Lihat "Android Build & Release" workflow**
4. **Jika sudah green (✅)**, berarti build successful!

---

## 📥 Download APK dari GitHub

### Cara 1: Dari Actions (Recommended)

1. **Buka repository** → Click "Actions"
2. **Klik workflow run terbaru** (ditandai dengan commit message)
3. **Scroll down ke "Artifacts" section**
4. **Download:**
   - `hadez-academy-debug` - Untuk testing
   - `hadez-academy-release-unsigned` - Production version

### Cara 2: Dari Releases

1. **Buka repository** → Click "Releases"
2. **Click release terbaru**
3. **Download APK files**

---

## 🔧 GitHub Actions Workflow

Workflow yang sudah tersedia:

### File: `.github/workflows/android-build.yml`

**Triggers:**
- Push ke main branch
- Push ke develop branch
- Pull requests
- Manual trigger (workflow_dispatch)

**Jobs:**
1. **Checkout Code** - Clone repository
2. **Setup JDK 17** - Setup Java environment
3. **Setup Android SDK** - Setup Android tools
4. **Build Debug APK** - Generate debug.apk
5. **Build Release APK** - Generate release-unsigned.apk
6. **Upload Artifacts** - Upload untuk download
7. **Create Build Summary** - Build info
8. **Comment on PR** - Auto comment di pull requests

---

## 📊 Monitoring Builds

### Check Build Status

1. **Buka repository**
2. **Click Actions tab**
3. **Lihat daftar workflow runs**

Status:
- ✅ **Green** = Build success
- ❌ **Red** = Build failed
- ⏳ **Yellow** = Build in progress

### View Build Logs

1. **Click workflow run**
2. **Click "build" job**
3. **Expand step-step yang ingin dilihat**
4. **Lihat output/error messages**

---

## 🎯 Common Tasks

### Push New Changes

```bash
# Make changes di local
# Edit file apapun yang ingin diubah

# Stage changes
git add .

# Commit
git commit -m "Deskripsi perubahan yang dibuat"

# Push ke GitHub
git push origin main
```

### Create Feature Branch

```bash
# Create dan checkout branch baru
git checkout -b feature/new-feature

# Make changes & commit
git add .
git commit -m "Add new feature"

# Push branch ke GitHub
git push origin feature/new-feature

# Di GitHub: Create Pull Request
# Wait untuk review & merge
```

### Create Release

```bash
# Create tag untuk release
git tag -a v1.1.0 -m "Release version 1.1.0"

# Push tag ke GitHub
git push origin v1.1.0

# Di GitHub: Actions akan auto-create Release dengan APK
```

### Update Existing Commit

```bash
# Jika need to update latest commit
git add .
git commit --amend --no-edit
git push origin main --force-with-lease

# ⚠️ Hati-hati dengan --force, hanya gunakan jika absolutely necessary
```

---

## 🐛 Troubleshooting

### Issue: "Permission denied (publickey)"

**Solution:**
```bash
# Setup SSH key (recommended)
# Follow: https://docs.github.com/en/authentication/connecting-to-github-with-ssh

# Atau gunakan HTTPS dengan personal access token:
git remote set-url origin https://YOUR-TOKEN@github.com/YOUR-USERNAME/hadez-academy.git
```

### Issue: "Build Failed" di GitHub Actions

**Check logs:**
1. Buka Actions → Click failed workflow
2. Click "build" job
3. Cari error messages
4. Common causes:
   - JDK version mismatch
   - Gradle sync issues
   - Missing dependencies

**Solution:**
```bash
# Local: Clean dan rebuild
./gradlew clean
./gradlew build

# Jika masih error, push ke GitHub
# GitHub Actions akan mencoba rebuild
```

### Issue: "Artifacts not found"

**Reason:**
- Build failed
- APK path tidak correct

**Solution:**
1. Check build logs
2. Ensure build completed successfully
3. Try manual rebuild

---

## 📝 GitHub Settings Recommendations

### 1. Branch Protection

1. **Repository Settings** → **Branches**
2. **Click "Add rule"**
3. **Branch name pattern:** main
4. **Check:**
   - ✅ Require a pull request before merging
   - ✅ Require approvals (1)
   - ✅ Require status checks to pass

### 2. Secrets (untuk future)

Jika akan integrate dengan backend/APIs:

1. **Repository Settings** → **Secrets**
2. **Add New Secret:**
   ```
   Name: API_KEY
   Value: your-api-key-here
   ```

### 3. Actions Permissions

1. **Repository Settings** → **Actions**
2. **Ensure GitHub Actions enabled**
3. **Workflow permissions: Read & Write**

---

## 🚀 Useful Git Commands

```bash
# Check status
git status

# View commit history
git log --oneline

# View branches
git branch -a

# Switch branch
git checkout branch-name

# Create & switch branch
git checkout -b new-branch

# Delete branch (local)
git branch -d branch-name

# Delete branch (remote)
git push origin --delete branch-name

# Undo last commit (keep changes)
git reset --soft HEAD~1

# Undo last commit (discard changes)
git reset --hard HEAD~1

# View changes
git diff

# Stash changes (temporary save)
git stash
git stash pop
```

---

## 📚 GitHub Markdown Tips

### Untuk README.md

```markdown
# Heading 1
## Heading 2
### Heading 3

**Bold text**
*Italic text*
~~Strikethrough~~

- Bullet point
1. Numbered point

`Inline code`

```python
# Code block
print("Hello")
```

[Link text](https://example.com)
![Image alt](image-url)

| Column 1 | Column 2 |
|----------|----------|
| Data 1   | Data 2   |
```

---

## ✅ Final Checklist

- [ ] Create GitHub repository
- [ ] Push project files to GitHub
- [ ] Verify files ter-upload
- [ ] Check GitHub Actions runs & passes
- [ ] Download APK from Actions
- [ ] Test APK di device/emulator
- [ ] Update README dengan correct links
- [ ] Share repository link

---

## 🎯 Next Steps

Setelah setup GitHub:

1. **Share Repository**
   ```
   https://github.com/YOUR-USERNAME/hadez-academy
   ```

2. **Share APK Download Link**
   ```
   https://github.com/YOUR-USERNAME/hadez-academy/actions
   → Click latest workflow run
   → Download hadez-academy-debug artifact
   ```

3. **Keep Repository Updated**
   - Push new features regularly
   - Create releases untuk stable versions
   - Update documentation

4. **Engage Community**
   - Add issues & labels
   - Respond to pull requests
   - Update README dengan screenshots

---

## 📞 Help & Support

### Official Resources
- GitHub Docs: https://docs.github.com
- Git Documentation: https://git-scm.com/doc
- GitHub Actions: https://docs.github.com/en/actions

### Useful Links
- GitHub Flavored Markdown: https://github.github.com/gfm/
- Choose License: https://choosealicense.com/
- Git Cheatsheet: https://training.github.com/

---

**Happy Coding! 🚀**

**Made with ❤️ for Trading Community**
