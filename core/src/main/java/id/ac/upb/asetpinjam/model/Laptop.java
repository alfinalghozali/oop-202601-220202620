package id.ac.upb.asetpinjam.model;

/** Minggu 3: aset berupa laptop. Spesifikasi dan nomor inventaris tidak boleh kosong. */
public class Laptop extends Aset {
    private String spesifikasi;
    private String nomorInventaris;

    // TODO minggu 3: field spesifikasi dan nomorInventaris.

    public Laptop(String kode, String nama, String spesifikasi, String nomorInventaris) {
        super(kode, nama);
        if (spesifikasi == null || spesifikasi.trim().isEmpty()) {
            throw new IllegalArgumentException("Spesifikasi tidak boleh null atau kosong");
        }
        if (nomorInventaris == null || nomorInventaris.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor inventaris tidak boleh null atau kosong");
        }
        this.spesifikasi = spesifikasi;
        this.nomorInventaris = nomorInventaris;
    }

    public String getSpesifikasi() {
        return spesifikasi;
    }

    public void setSpesifikasi(String spesifikasi) {
        if (spesifikasi == null || spesifikasi.trim().isEmpty()) {
            throw new IllegalArgumentException("Spesifikasi laptop tidak boleh kosong");
        }
        this.spesifikasi = spesifikasi;
    }

    public String getNomorInventaris() {
        return nomorInventaris;
    }

    public void setNomorInventaris(String nomorInventaris) {
        if (nomorInventaris == null || nomorInventaris.trim().isEmpty()) {
            throw new IllegalArgumentException("Nomor inventaris laptop tidak boleh kosong");
        }
        this.nomorInventaris = nomorInventaris;
    }
    
    @Override
    public JenisAset getJenis() {
        return JenisAset.LAPTOP;
    }

    // TODO minggu 3: override getJenis(). Minggu 4: override hitungDenda(int).
}
