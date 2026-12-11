package id.ac.upb.asetpinjam.mahasiswa;

import static org.junit.jupiter.api.Assertions.*;

import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.exception.StatusTidakSahException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.*;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class MahasiswaMinggu10Test {

    @Test
    void factoryMembuatRuangValid() {
        Aset aset = AsetFactory.buat(JenisAset.RUANG, "R-101", "Ruang Rapat", "30");
        assertInstanceOf(Ruang.class, aset);
        assertEquals(30, ((Ruang) aset).getKapasitas());
    }

    @Test
    void factoryMembuatLaptopValid() {
        Aset aset = AsetFactory.buat(JenisAset.LAPTOP, "L-01", "ThinkPad", "RAM 16GB", "INV-2026-01");
        assertInstanceOf(Laptop.class, aset);
        assertEquals("INV-2026-01", ((Laptop) aset).getNomorInventaris());
    }

    @Test
    void factoryMelemparExceptionJikaAtributSalah() {
        assertThrows(IllegalArgumentException.class, () ->
            AsetFactory.buat(JenisAset.RUANG, "R-102", "Aula", "bukan-angka")
        );
        assertThrows(IllegalArgumentException.class, () ->
            AsetFactory.buat(JenisAset.LAPTOP, "L-02", "MacBook", "HanyaSatuAtribut")
        );
    }

    @Test
    void layananDendaMenolakAturanNull() {
        assertThrows(IllegalArgumentException.class, () -> new LayananDenda(null));
    }

    @Test
    void layananDendaBeralihStrategiDinamis() {
        Aset laptop = AsetFactory.buat(JenisAset.LAPTOP, "L-03", "Asus", "i7", "INV-03");
        LayananDenda layananFlat = new LayananDenda(new DendaFlat());
        LayananDenda layananProgresif = new LayananDenda(new DendaProgresif());

        long hasilFlat = layananFlat.hitung(laptop, 5);
        long hasilProgresif = layananProgresif.hitung(laptop, 5);

        assertEquals(0, layananProgresif.hitung(laptop, 0));
        assertTrue(hasilProgresif >= hasilFlat);
    }

    @Test
    void peminjamanMenolakPerpindahanStatusTidakSah() {
        Peminjam mhs = new Peminjam("220202620", "Mahasiswa Uji");
        Aset ruang = AsetFactory.buat(JenisAset.RUANG, "R-103", "Lab Komputer", "40");
        LocalDateTime mulai = LocalDateTime.of(2026, 12, 12, 8, 0);
        Peminjaman p = new Peminjaman("P-01", mhs, ruang, mulai, mulai.plusHours(2));

        assertThrows(StatusTidakSahException.class, () -> p.ubahStatus(StatusPeminjaman.DIKEMBALIKAN));
        p.ubahStatus(StatusPeminjaman.DISETUJUI);
        assertEquals(StatusPeminjaman.DISETUJUI, p.getStatus());
    }

    @Test
    void jadwalMelemparExceptionSaatBentrok() {
        Peminjam mhs1 = new Peminjam("220202620", "Mahasiswa A");
        Peminjam mhs2 = new Peminjam("220202621", "Mahasiswa B");
        Aset ruang = AsetFactory.buat(JenisAset.RUANG, "R-104", "Ruang Seminar", "50");
        LocalDateTime t1 = LocalDateTime.of(2026, 12, 12, 9, 0);

        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        jadwal.ajukan(new Peminjaman("P-01", mhs1, ruang, t1, t1.plusHours(2)));

        assertThrows(PeminjamanBentrokException.class, () ->
            jadwal.ajukan(new Peminjaman("P-02", mhs2, ruang, t1.plusHours(1), t1.plusHours(3)))
        );
    }

    @Test
    void jadwalMelemparExceptionSaatKuotaLaptopHabis() {
        Peminjam mhs = new Peminjam("220202620", "Mahasiswa A");
        Aset laptop1 = AsetFactory.buat(JenisAset.LAPTOP, "L-10", "Laptop 1", "i5", "INV-10");
        Aset laptop2 = AsetFactory.buat(JenisAset.LAPTOP, "L-11", "Laptop 2", "i5", "INV-11");
        LocalDateTime t1 = LocalDateTime.of(2026, 12, 12, 10, 0);

        JadwalPeminjaman jadwal = new JadwalPeminjaman(1);
        Peminjaman p1 = new Peminjaman("P-01", mhs, laptop1, t1, t1.plusHours(2));
        p1.ubahStatus(StatusPeminjaman.DISETUJUI);
        jadwal.ajukan(p1);

        Peminjaman p2 = new Peminjaman("P-02", mhs, laptop2, t1, t1.plusHours(2));
        assertThrows(KuotaHabisException.class, () -> jadwal.ajukan(p2));
    }
}