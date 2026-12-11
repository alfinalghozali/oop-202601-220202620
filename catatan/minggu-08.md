# Catatan Minggu 08: Ujian Tengah Semester (UTS)

## Yang saya kerjakan
Pada minggu ini, saya melaksanakan Ujian Tengah Semester (UTS) mata kuliah Pemrograman Berorientasi Objek. Ujian mencakup evaluasi analisis perbandingan tiga paradigma pemrograman (Prosedural, OOP, dan Fungsional), perhitungan denda berdasarkan studi kasus Aset-Pinjam (Paket A - Proyektor), perancangan diagram kelas UML beserta relasi dan multiplicity-nya, identifikasi pelanggaran prinsip SOLID, serta penulisan sketsa kode *overriding* dan *repository*.

## Keputusan desain
Dalam menjawab studi kasus perancangan pada UTS, saya menerapkan pemisahan tanggung jawab (SRP) dan prinsip *Open/Closed* (OCP) dengan menggunakan abstraksi kelas `Aset`, antarmuka `DapatDipinjam`, serta *dependency injection* pada `PeminjamanService` melalui antarmuka `PeminjamanRepository` agar kode terhindar dari rangkaian percabangan `instanceof`.

## Kendala
Kendala utama saat mengerjakan ujian adalah memastikan ketepatan notasi relasi UML (*generalization*, *realization*, dan *association* beserta *multiplicity*-nya) serta merangkum analisis perbandingan paradigma dan prinsip SOLID secara padat dalam batas maksimal dua kalimat sesuai instruksi soal.

## Penggunaan AI
- Alat yang dipakai: Tidak memakai (ujian dilaksanakan secara mandiri sesuai aturan evaluasi UTS).
- Bagian yang dibantu AI: Tidak ada.
- Prompt utama: Tidak ada.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada.
- Satu hal yang saya pahami lebih baik sekarang:
 