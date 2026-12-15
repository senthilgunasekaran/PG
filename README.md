# PG Manager – Android app

The Android app opens your PG Manager website full-screen on the phone. Everything you do in the app is saved on the same website and database, so the phone and the computer always show the same data.

**What the app adds on top of the website**
- An app icon on the phone, opening straight into your PG (you stay logged in).
- **Take a photo** with the camera when adding a member's photo or Aadhaar card. Big photos are made smaller and turned the right way up before uploading.
- WhatsApp reminders and phone numbers open WhatsApp and the dialer.
- Report CSV files download into the phone's Downloads folder.
- A clear "can't reach your PG" screen with **Try again** and **Change website address** when the internet or server is down.

On first launch the app asks for your website address. Examples:
- On hosting: `mypg.infinityfreeapp.com`
- XAMPP on your computer: `192.168.1.5/pg-manager`. Use your computer's Wi-Fi address (run `ipconfig` and look for **IPv4 Address**), and keep the phone on the same Wi-Fi. `localhost` won't work on a phone.

To change the address later, open **App settings** in the app's menu.

---

## Option A: Get the APK from GitHub (no software to install)
1. Create a free account at github.com, then click **New repository**. Name it `pg-manager-android` and click **Create repository**.
2. Click **uploading an existing file**. Drag in **everything inside this folder**, including the hidden `.github` folder, then click **Commit changes**.
   - Tip: if your computer hides the `.github` folder, use GitHub Desktop, or create the file on GitHub with **Add file → Create new file**. Name it `.github/workflows/build-apk.yml` and paste in the contents.
3. Open the **Actions** tab. The build "Build APK" starts by itself and takes about 4–6 minutes.
4. When it shows a green tick, click it. Under **Artifacts**, download **PG-Manager-APK** and unzip it. Inside is `PG-Manager.apk`.
5. Send the APK to your phone (WhatsApp to yourself, Google Drive or a USB cable) and open it. Android will ask you to allow **Install unknown apps** for that app once.

## Option B: Build in Android Studio
1. Install Android Studio from developer.android.com/studio.
2. Choose **File → Open**, pick this folder, and wait for "Gradle sync" to finish (the first time downloads a lot).
3. Choose **Build → Build App Bundle(s) / APK(s) → Build APK(s)**, then click **locate** in the popup. The file is `app/build/outputs/apk/debug/app-debug.apk`.
4. Or connect your phone with USB debugging on, and press ▶ Run to install it directly.

## Optional: open your site without asking
In `app/build.gradle`, set your address and rebuild:
```
buildConfigField 'String', 'DEFAULT_URL', '"https://mypg.infinityfreeapp.com"'
```

## Before the Play Store
The APK above is a test build, which is fine for you and your staff to install. For the Play Store, change `applicationId` in `app/build.gradle` to your own (for example `com.yourname.pgmanager`). Then create a signed release in Android Studio with **Build → Generate Signed Bundle / APK**. Keep that key file safe, because you need it for every update.
