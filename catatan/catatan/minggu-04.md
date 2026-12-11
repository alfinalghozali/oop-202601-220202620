# Catatan Minggu 04: Polymorphism (Overriding & Overloading)

## Yang saya kerjakan
Saya menerapkan polimorfisme dengan melakuakan overriding pada metode `hitungDenda(int)` di masing-masing subclass (`Ruang` 1x, `Laptop` 2x, `AlatLab` 4x multiplier). Selain itu, saya menambahkan dua metode `cari` pada `KatalogAset` memanfaatkan method overloading (pencarian berdasarkan kata kunci nama dan kombinasi kata kunci dengan jenis aset).

## Keputusan desain
Perhitungan denda menggunakan multiplier jenis aset dikalikan tarif dasar dari `Varian.aktif().dendaPerHari`. Nilai hari negatif akan langsung melempar `IllegalArgumentException`.

## Kendala
Memastikan penanganan *case-insensitive* pada pencarian kata kunci nama di kelas `KatalogAset`.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: Penulisan overriding `hitungDenda` dan overloading `cari` di `KatalogAset.java`.
- Prompt utama: "sekarang minggu ke 3,4,5"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada.
- Satu hal yang saya pahami lebih baik sekarang:
  Saya dapat membedakan dengan jelas antara method overriding (perubahan perilaku di subclass) dan overloading (nama metode sama dengan parameter berbeda).