package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Ruang;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class BatasBentrokTest {

    @Test
    void selesaiSamaDenganMulai() {
        Peminjam mhs1 = new Peminjam("220202620", "Mahasiswa A");
        Peminjam mhs2 = new Peminjam("220202621", "Mahasiswa B");
        Ruang ruang = new Ruang("R-01", "Ruang Rapat", 20);

        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        LocalDateTime jam09 = LocalDateTime.of(2026, 12, 12, 9, 0);
        LocalDateTime jam11 = LocalDateTime.of(2026, 12, 12, 11, 0);
        LocalDateTime jam13 = LocalDateTime.of(2026, 12, 12, 13, 0);

        Peminjaman p1 = new Peminjaman("P-01", mhs1, ruang, jam09, jam11);
        Peminjaman p2 = new Peminjaman("P-02", mhs2, ruang, jam11, jam13);

        jadwal.tambah(p1);
        assertThat(jadwal.bentrok(p2)).isFalse();
    }
}