package id.ac.upb.asetpinjam.model;

/**
 * Minggu 2: Class, Object, Encapsulation.
 */
public class Aset {

    private final String kode;
    private String nama;
    private StatusAset status;
    private Kondisi kondisi;

    public Aset(String kode, String nama) {
        if (kode == null || kode.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode tidak boleh null atau kosong");
        }
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh null atau kosong");
        }
        this.kode = kode;
        this.nama = nama;
        this.status = StatusAset.TERSEDIA;
        this.kondisi = Kondisi.BAIK;
    }

    public Aset(String kode, String nama, StatusAset status, Kondisi kondisi) {
        if (kode == null || kode.trim().isEmpty()) {
            throw new IllegalArgumentException("Kode tidak boleh null atau kosong");
        }
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh null atau kosong");
        }
        if (status == null) {
            throw new IllegalArgumentException("Status tidak boleh null");
        }
        if (kondisi == null) {
            throw new IllegalArgumentException("Kondisi tidak boleh null");
        }
        this.kode = kode;
        this.nama = nama;
        this.status = status;
        this.kondisi = kondisi;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh null atau kosong");
        }
        this.nama = nama;
    }

    public StatusAset getStatus() {
        return status;
    }

    public void setStatus(StatusAset status) {
        if (status == null) {
            throw new IllegalArgumentException("Status tidak boleh null");
        }
        this.status = status;
    }

    public Kondisi getKondisi() {
        return kondisi;
    }

    public void setKondisi(Kondisi kondisi) {
        if (kondisi == null) {
            throw new IllegalArgumentException("Kondisi tidak boleh null");
        }
        this.kondisi = kondisi;
    }

    // Stub method agar tidak error kompilasi di tes minggu selanjutnya
    public JenisAset getJenis() {
        return null;
    }

    public int hitungDenda(int hari) {
        return 0;
    }

    public boolean bisaDipinjam() {
        return this.status == StatusAset.TERSEDIA && this.kondisi != Kondisi.RUSAK_BERAT;
    }
}