# Catatan Minggu 05: Abstraksi dan Interface

## Yang saya kerjakan
Saya menerapkan abstraksi dengan membuat dan menghubungkan interface `DapatDipinjam` pada kelas `Aset`. Metode `bisaDipinjam()` memvalidasi apakah suatu aset layak dipinjam berdasarkan syarat status `TERSEDIA` dan kondisi bukan `RUSAK_BERAT`.

## Keputusan desain
Antarmuka `DapatDipinjam` dipisahkan ke dalam package `kontrak` agar memenuhi prinsip pemisahan antarmuka (Interface Segregation Principle).

## Kendala
Memahami pemisahan tanggung jawab antara kontrak antarmuka dan implementasi riil pada model data.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: Implementasi interface `DapatDipinjam` dan berkas catatan minggu 5.
- Prompt utama: "sekarang minggu ke 3,4,5"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada.
- Satu hal yang saya pahami lebih baik sekarang:
  Abstraksi membantu menyembunyikan detail kompleksitas implementasi di balik antarmuka standar.