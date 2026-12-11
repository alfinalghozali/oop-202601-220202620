# Catatan Minggu 06: Dokumen dan Diagram UML

## Yang saya kerjakan
Saya menyiapkan dokumen perancangan arsitektur perangkat lunak berupa Class Diagram (`class.puml`), Sequence Diagram (`sequence.puml`), serta penjelasan prinsip SOLID (`solid.md`) di dalam folder `docs/uml/`. Dokumen ini memberikan gambaran hierarki kelas dan alur pengajuan peminjaman aset pada sistem Aset-Pinjam.

## Keputusan desain
Diagram kelas dirancang berorientasi pada prinsip Single Responsibility (SRP) dan Open/Closed (OCP), di mana hierarki penambahan jenis aset dapat dilakukan tanpa mengubah logika utama kelas induk.

## Kendala
Merancang Sequence Diagram yang mencakup alur alt (alternatif) antara skenario sukses dan skenario bentrok secara tepat.

## Penggunaan AI
- Alat yang dipakai: Gemini
- Bagian yang dibantu AI: Penulisan draf diagram PlantUML dan dokumen `solid.md`.
- Prompt utama: "sekarang minggu 6 dan 7"
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak ada.
- Satu hal yang saya pahami lebih baik sekarang:
  Pentingnya memvisualisasikan rancangan sistem menggunakan UML sebelum mengimplementasikan logika kompleks.