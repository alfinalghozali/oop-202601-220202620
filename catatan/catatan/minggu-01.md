# Catatan Minggu 01: Paradigma Pemrograman dan Setup

## Yang saya kerjakan
Pada minggu ini, saya menyelesaikan tugas modul pertama untuk membandingkan tiga paradigma pemrograman di Java 21, yaitu Prosedural, Object-Oriented Programming (OOP), dan Fungsional. Saya mengisi data diri berupa NIM dan nama pada berkas `mahasiswa.properties`. Selanjutnya, saya melengkapi implementasi fungsi `sapa` pada kelas `HelloProsedural.java`, `HelloOOP.java`, dan `HelloFungsional.java` agar menghasilkan teks sapaan yang sesuai dengan ketentuan tes otomatis. Saya juga telah mengonfigurasi alur kerja pengumpulan tugas menggunakan Git dan GitHub Desktop.

## Keputusan desain
Saya menyamakan format keluaran teks sapaan pada ketiga kelas agar konsisten memuat kata "Aset-Pinjam", nama, serta NIM. Pada `HelloProsedural`, saya menggunakan method statis langsung. Pada `HelloOOP`, saya menerapkan enkapsulasi dengan field `private` dan menginisialisasi atribut melalui konstruktor. Pada `HelloFungsional`, saya menggunakan *lambda expression* bertipe `Function<String, String>` untuk mengembalikan fungsi yang memetakan nama menjadi string sapaan.

## Kendala
Kendala awal yang saya alami adalah belum terbiasanya saya dengan perintah Git di terminal Windows (PowerShell) yang sempat mengalami error *command not recognized*. Kendala ini berhasil saya atasi dengan menggunakan aplikasi GUI **GitHub Desktop** untuk mengelola repositori, melakukan commit, serta mempublikasikan (*push*) hasil pengerjaan ke GitHub online.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: 
  - Penyesuaian perintah terminal dan konfigurasi Git/GitHub Desktop.
  - Implementasi fungsi lambda `Function<String, String>` pada `HelloFungsional.java`.
  - Penulisan konstruktor dan field private pada `HelloOOP.java`.
- Prompt utama:
  1. "git : The term 'git' is not recognized ... saya masih mendapatkan error"
  2. "bantu saya mengerjakannya: HelloFungsional.java"
  3. "bantu saya mengerjakannya: HelloOOP.java"
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
  Saya menyesuaikan format string sapaan agar tetap menggunakan data dari `Varian.aktif()` sehingga sesuai dengan struktur yang diharapkan oleh berkas tes otomatis unit test (`Minggu01Test.java`).
- Satu hal yang saya pahami lebih baik sekarang:
  Saya memahami perbedaan fundamental antara paradigma Prosedural (eksekusi fungsi statis langsung), OOP (pembungkusan data dalam objek ber-state), dan Fungsional (fungsi sebagai nilai/first-class citizen menggunakan lambda).