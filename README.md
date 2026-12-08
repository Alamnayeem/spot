# Gainer Hunter - Android APK (GitHub Actions)

## APK বানানোর নিয়ম
1. GitHub-এ নতুন repository বানান (public বা private)।
2. ZIP খুলে ভেতরের সব ফাইল ও ফোল্ডার repository-তে আপলোড করুন (Add file -> Upload files)।
   - `.github` ফোল্ডার আপলোড না হলে: Add file -> Create new file -> নাম লিখুন `.github/workflows/build.yml` -> ZIP-এর ভেতরের build.yml-এর লেখা paste করে Commit করুন।
3. Actions ট্যাবে "Build APK" চলবে (৩-৬ মিনিট)। শেষ হলে সেই run খুলুন -> নিচে Artifacts -> `GainerHunter-apk` ডাউনলোড করুন।
4. ZIP খুলে `app-debug.apk` ফোনে ইনস্টল করুন (Unknown sources চালু করতে হতে পারে)।

## প্রথমবার খোলার পর
- Notification permission দিন।
- Battery দেখালে "Allow / Don't optimize" দিন।
- Xiaomi/Oppo/Vivo/Samsung ফোনে: Settings -> Apps -> Gainer Hunter -> Battery -> "No restrictions" এবং Autostart চালু করুন।
- ব্যাক বাটন চাপলে অ্যাপ বন্ধ হয় না, ব্যাকগ্রাউন্ডে চলতে থাকে। পুরোপুরি বন্ধ করতে নোটিফিকেশন থেকে বা Settings -> Force stop।
- 🔔 বাটন চাপলে একটা টেস্ট নোটিফিকেশন আসবে।

বিল্ড এরর হলে Actions-এর লাল run খুলে এররের লেখাটা কপি করে পাঠান।
