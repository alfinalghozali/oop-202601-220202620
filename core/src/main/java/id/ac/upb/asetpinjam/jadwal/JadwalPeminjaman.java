package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Jadwal peminjaman di memori.
 *
 * <p>Minggu 7: bentrok, semuaUrutMulai, perAset, hapus. Minggu 9: ajukan (melempar exception).
 * tambah() DISEDIAKAN dan sengaja TIDAK memeriksa apa pun.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah apa adanya tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /**
     * Minggu 7: true jika {@code baru} bentrok dengan peminjaman yang sudah ada untuk ASET YANG SAMA.
     */
    public boolean bentrok(Peminjaman baru) {
        if (baru == null || baru.getAset() == null) {
            return false;
        }

        for (Peminjaman p : daftar) {
            // Hanya periksa untuk ASET YANG SAMA
            if (p.getAset().getKode().equals(baru.getAset().getKode())) {
                // Abaikan peminjaman yang DITOLAK atau DIBATALKAN
                if (p.getStatus() != StatusPeminjaman.DITOLAK && p.getStatus() != StatusPeminjaman.DIBATALKAN) {
                    // Menggunakan getMulai() dan getSelesai()
                    if (baru.getMulai().isBefore(p.getSelesai()) && 
                        baru.getSelesai().isAfter(p.getMulai())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /** Minggu 7: semua peminjaman, diurutkan menurut waktu mulai (gunakan Comparator). */
    public List<Peminjaman> semuaUrutMulai() {
        return daftar.stream()
            .sorted(Comparator.comparing(Peminjaman::getMulai))
            .collect(Collectors.toList());
    }

    /** Minggu 7: peminjaman dikelompokkan menurut kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        return daftar.stream()
            .collect(Collectors.groupingBy(p -> p.getAset().getKode()));
    }

    /** Minggu 7: hapus peminjaman berdasarkan id. True jika ada yang terhapus. */
    public boolean hapus(String id) {
        if (id == null) {
            return false;
        }
        return daftar.removeIf(p -> id.equals(p.getId()));
    }

    /**
     * TODO minggu 9: periksa lalu tambahkan.
     */
    public void ajukan(Peminjaman baru) {if (baru == null) {
        throw new IllegalArgumentException("Peminjaman tidak boleh null");
    }

    // 1. Cek bentrok waktu pada aset yang sama
    if (bentrok(baru)) {
        throw new PeminjamanBentrokException("Jadwal peminjaman bentrok dengan peminjaman lain pada aset yang sama.");
    }

    // 2. Cek kuota laptop aktif (status DISETUJUI atau DIPINJAM)
    if (baru.getAset().getJenis() == JenisAset.LAPTOP) {
        long jumlahLaptopAktif = daftar.stream()
            .filter(p -> p.getPeminjam().getNim().equals(baru.getPeminjam().getNim()))
            .filter(p -> p.getAset().getJenis() == JenisAset.LAPTOP)
            .filter(p -> p.getStatus() == StatusPeminjaman.DISETUJUI || p.getStatus() == StatusPeminjaman.DIPINJAM)
            .count();

        if (jumlahLaptopAktif >= kuotaLaptop) {
            throw new KuotaHabisException("Kuota peminjaman laptop untuk peminjam ini sudah mencapai batas (" + kuotaLaptop + ").");
        }
    }

    // 3. Jika lolos semua validasi, tambahkan ke daftar
    daftar.add(baru);}
}