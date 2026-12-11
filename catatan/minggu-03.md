# Catatan Minggu 03: Inheritance dan Hierarki Class

## Yang saya kerjakan
Saya membuat subclass `Ruang`, `Laptop`, dan `AlatLab` yang menginduk pada kelas `Aset`. Setiap subclass menggunakan `super` untuk memanggil konstruktor induk serta mengimplementasikan metode `getJenis()` sesuai jenis aset masing-masing. Validasi khusus ditambahkan pada atribut khas tiap subclass.

## Keputusan desain
Atribut umum seperti `kode`, `nama`, `status`, dan `kondisi` diletakkan pada kelas induk `Aset`, sedangkan atribut spesifik seperti `kapasitas` (Ruang), `spesifikasi` dan `nomorInventaris` (Laptop), serta `laboratorium` dan `tingkatRisiko` (AlatLab) diletakkan di subclass masing-masing.

## Kendala
Keterbatasan inheritance: Jika di kemudian hari ada "Laptop Lab" yang membutuhkan sifat Laptop sekaligus AlatLab, Java tidak mendukung multiple inheritance. Komposisi lebih tepat digunakan dalam skenario tersebut.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: Pembuatan subclass `Ruang`, `Laptop`, `AlatLab` dan draf `catatan/minggu-03.md`.
- Prompt utama: "sekarang minggu ke 3,4,5"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada.
- Satu hal yang saya pahami lebih baik sekarang:
  Saya memahami kapan inheritance berguna (hierarki *is-a*) dan kapan komposisi lebih disarankan untuk menghindari hirarki kelas yang terlalu kaku.