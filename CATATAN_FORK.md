# Catatan Fork (VlilO)

- Nama aplikasi diganti menjadi VlilO (nama package tetap `com.project.lumina` agar JNI native tetap berfungsi).

Perubahan dari LuminaClient RC 4.1.18 (GPL-3.0-or-later, lisensi asli tetap dipertahankan):

- Verifikasi Linkvertise dihapus total: `SessionManager` menjadi stub yang selalu valid,
  deep link `lumina://auth` dihapus dari manifest, konstanta `API.LVAUTH` dihapus,
  dan toast "Session valid" dihapus dari `LaunchActivity`.
- Pengecekan tanda tangan (SHA1) tidak diubah, karena sudah cocok dengan `buildKey.jks` bawaan repo.

## Build

```
chmod +x gradlew
./gradlew assembleRelease
```

APK ada di `app/build/outputs/apk/release/`.

## Catatan versi Minecraft

Codec protokol yang tersedia di repo ini hanya sampai v898 (protokol 897).
Dukungan untuk versi Minecraft Bedrock yang lebih baru butuh codec baru di folder `Protocol/bedrock-codec`
dan entri baru di `Lunaris/src/main/cpp/ProtocolHelper.cpp`.

## Build lewat GitHub Actions

- `app/google-services.json` adalah file placeholder (Firebase tidak aktif) supaya build bisa jalan tanpa akun Firebase asli.
- Setelah push ke GitHub, buka tab Actions, jalankan "Build APK VlilO", lalu unduh APK dari Artifacts.
- Kalau build gagal, log error-nya terlihat di tab Actions.

## Pengecekan versi Minecraft

`VersionCheckerActivity` tidak lagi memakai daftar putih `supportedVersions` dari server.
Versi dianggap cocok kalau >= `minimumVersion` (default pesan: 1.26.0.2).
Catatan: ini hanya melewati layar "Incompatible Minecraft Version". Codec protokol di aplikasi
tetap sampai v898, jadi di dalam game versi yang jauh lebih baru bisa gagal tersambung.
