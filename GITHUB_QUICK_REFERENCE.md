# ⚡ GitHub Quick Reference - Hadez Academy

## 🎯 Cepat & Mudah - Copy-Paste Commands

### Prerequisites
- ✅ GitHub account (https://github.com)
- ✅ Git installed
- ✅ Create repository: https://github.com/new

---

## 🚀 PUSH KE GITHUB - 7 PERINTAH SAJA

```powershell
# 1. Navigate ke project folder
cd "d:\Visual Code Project\app android hadez"

# 2. Initialize git
git init

# 3. Configure (first time only)
git config --global user.name "Your Name"
git config --global user.email "your@email.com"

# 4. Add all files
git add .

# 5. First commit
git commit -m "Initial commit: Hadez Academy v1.0.0"

# 6. Set remote (GANTI YOUR-USERNAME)
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/hadez-academy.git

# 7. Push ke GitHub
git push -u origin main
```

---

## ✅ Verifikasi

```bash
# Check remote
git remote -v
# Output: origin  https://github.com/YOUR-USERNAME/hadez-academy.git

# Check status
git status
# Output: On branch main, nothing to commit
```

---

## 📥 Download APK

### Dari GitHub Actions
1. Buka: https://github.com/YOUR-USERNAME/hadez-academy
2. Click "Actions" tab
3. Click workflow run terbaru (top)
4. Scroll ke "Artifacts"
5. Download "hadez-academy-debug"

### Atau Dari Releases
1. Click "Releases" tab
2. Click v1.0.0
3. Download APK

---

## 📤 Update Repository

```bash
# Edit files locally

# Stage & commit
git add .
git commit -m "Description of changes"

# Push
git push origin main
```

**GitHub Actions akan otomatis build APK baru!**

---

## 🔑 Test Credentials

```
Admin:
  user: admin
  pass: admin

Member:
  user: member
  pass: member
```

---

## 📊 GitHub Actions Status

| Status | Meaning |
|--------|---------|
| ✅ Green | Build Success |
| ❌ Red | Build Failed |
| ⏳ Yellow | Building... |

Check di: https://github.com/YOUR-USERNAME/hadez-academy/actions

---

## 🚨 Troubleshooting

| Problem | Solution |
|---------|----------|
| "Permission denied" | Use HTTPS with token: `https://TOKEN@github.com/...` |
| "Not a git repository" | `git init` di project folder |
| "Build failed" | Check Actions logs untuk error details |
| "Cannot push" | `git config --global user.name` & `git config --global user.email` |

---

## 🔗 Important Links

| What | Link |
|------|------|
| Create Repo | https://github.com/new |
| Your Repo | https://github.com/YOUR-USERNAME/hadez-academy |
| Download APK | https://github.com/YOUR-USERNAME/hadez-academy/actions |
| Releases | https://github.com/YOUR-USERNAME/hadez-academy/releases |

---

## 📝 Share Links

**Repository:**
```
https://github.com/YOUR-USERNAME/hadez-academy
```

**Download APK:**
```
https://github.com/YOUR-USERNAME/hadez-academy/actions
→ Click workflow run
→ Download artifact
```

**Documentation:**
```
https://github.com/YOUR-USERNAME/hadez-academy#readme
```

---

## ✨ Features Ready to Showcase

- ✅ Beautiful UI (Purple & Black theme)
- ✅ Smooth animations
- ✅ 5 Activities
- ✅ 8 Fragments
- ✅ News, Research, Modules management
- ✅ Admin & Member roles
- ✅ Complete documentation
- ✅ Ready to download & test

---

## 🎉 You're Ready!

1. Run 7 commands above ✅
2. GitHub Actions builds automatically ✅
3. Download APK ✅
4. Share repository link ✅

**Done! 🚀**

---

**Need help?** Check `PUSH_TO_GITHUB.md` for detailed steps
