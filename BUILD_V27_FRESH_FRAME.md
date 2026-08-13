# Ling Offline Automation V2.7 Fresh Frame

Package:
`com.lingoffline.automation.v27`

## Fokus perbaikan
V2.6 cepat mengambil sword pertama tetapi dapat macet pada sword kedua
karena frame setelah dash bisa masih berisi posisi kamera/hero sebelum dash.

V2.7:
- direct-frame 40 ms tetap dipertahankan
- Skill 2 gesture tetap cepat
- settle minimum setelah gesture: 105 ms
- wajib 3 frame BARU setelah dash
- hero harus stabil 2 frame sebelum memilih sword berikut
- arah dash terakhir ditekan 520 ms agar bekas sword tidak dipilih ulang
- target selection dicatat lebih detail di Logcat

Workflow:
`.github/workflows/build-apk-v27-fresh-frame.yml`

Artifact:
`LingOfflineAutomationV27-FreshFrame`

Install:
    adb install app-debug.apk

Live log:
    adb logcat -s LingAutoCapture:D LingAutoDetector:D LingAutoGesture:D *:S

Cari:
- SEQUENCE_START V2.7
- TARGET_SELECTED
- DASH#1 COMPLETED ... freshGate=3frames
- TARGET_SELECTED
- DASH#2 COMPLETED
