package id.ac.upb.asetpinjam.api.repository;

import id.ac.upb.asetpinjam.model.Aset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class AsetRepository {

    private final Map<String, Aset> penyimpanan = new ConcurrentHashMap<>();

    public List<Aset> findAll() {
        return new ArrayList<>(penyimpanan.values());
    }

    public Optional<Aset> findByKode(String kode) {
        return Optional.ofNullable(penyimpanan.get(kode));
    }

    public Aset save(Aset aset) {
        penyimpanan.put(aset.getKode(), aset);
        return aset;
    }

    public boolean deleteByKode(String kode) {
        return penyimpanan.remove(kode) != null;
    }
}