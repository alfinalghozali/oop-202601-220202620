package id.ac.upb.asetpinjam.katalog;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import java.util.ArrayList;
import java.util.List;

public class KatalogAset {
    private final List<Aset> daftarAset = new ArrayList<>();

    public void tambah(Aset aset) {
        if (aset != null) {
            daftarAset.add(aset);
        }
    }

    public List<Aset> getDaftarAset() {
        return daftarAset;
    }

    public List<Aset> cari(String kata) {
        List<Aset> hasil = new ArrayList<>();
        if (kata == null) return hasil;
        String kataLower = kata.toLowerCase();
        for (Aset aset : daftarAset) {
            if (aset.getNama() != null && aset.getNama().toLowerCase().contains(kataLower)) {
                hasil.add(aset);
            }
        }
        return hasil;
    }

    public List<Aset> cari(String kata, JenisAset jenis) {
        List<Aset> hasil = new ArrayList<>();
        if (kata == null || jenis == null) return hasil;
        String kataLower = kata.toLowerCase();
        for (Aset aset : daftarAset) {
            if (aset.getJenis() == jenis && aset.getNama() != null && aset.getNama().toLowerCase().contains(kataLower)) {
                hasil.add(aset);
            }
        }
        return hasil;
    }
}