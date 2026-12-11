# Catatan Minggu 02: Encapsulation dan Validasi State Aset

## Yang saya kerjakan
Saya membuat dan melengkapi enkapsulasi pada kelas `Aset.java` dengan menetapkan seluruh atribut sebagai `private`. Saya menambahkan validasi pada konstruktor dan method setter agar menolak nilai `null` atau string kosong dengan melempar `IllegalArgumentException`. Selain itu, saya memastikan bahwa field `kode` bersifat immutable (tidak memiliki setter) serta menetapkan status awal sebagai `TERSEDIA` dan kondisi awal sebagai `BAIK`.

## Keputusan desain
Saya memutuskan bahwa atribut `kode` bersifat final dan tidak memiliki setter karena kode merupakan identitas unik aset yang tidak boleh diubah setelah dibuat. Saya juga memilih untuk melakukan pembersihan string menggunakan `.trim()` pada nama dan kode untuk mengantisipasi masukan berupa karakter spasi kosong.

## Kendala
Memastikan semua percabangan validasi menangani nilai `null` dan string kosong secara tepat sesuai ekspektasi pengujian unit test.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: Implementasi validasi `Aset.java` dan penyiapan draf `catatan/minggu-02.md`.
- Prompt utama:
  1. "sekarang kita kerjakan minggu ke 2"
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
  Tidak ada penolakan, kode langsung disesuaikan dengan aturan pasti yang tertera pada `docs/minggu-02.md`.
- Satu hal yang saya pahami lebih baik sekarang:
  Saya memahami pentingnya prinsip enkapsulasi untuk menjaga konsistensi dan integritas data (*state*) objek melalui validasi di setter dan konstruktor.