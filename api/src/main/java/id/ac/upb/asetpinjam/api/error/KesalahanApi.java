package id.ac.upb.asetpinjam.api.error;

import id.ac.upb.asetpinjam.api.aset.AsetSudahAdaException;
import id.ac.upb.asetpinjam.api.aset.AsetTidakDitemukanException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AsetTidakDitemukanException.class)
    public ResponseEntity<KesalahanApi> tanganiTidakDitemukan(AsetTidakDitemukanException ex) {
        KesalahanApi body = new KesalahanApi(404, ex.getMessage(), Map.of());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(AsetSudahAdaException.class)
    public ResponseEntity<KesalahanApi> tanganiSudahAda(AsetSudahAdaException ex) {
        KesalahanApi body = new KesalahanApi(409, ex.getMessage(), Map.of());
        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<KesalahanApi> tanganiValidasi(MethodArgumentNotValidException ex) {
        Map<String, String> daftarKesalahan = new LinkedHashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            daftarKesalahan.put(error.getField(), error.getDefaultMessage());
        }
        KesalahanApi body = new KesalahanApi(400, "Validasi permintaan gagal", daftarKesalahan);
        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<KesalahanApi> tanganiArgumenTidakSah(IllegalArgumentException ex) {
        KesalahanApi body = new KesalahanApi(400, ex.getMessage(), Map.of());
        return ResponseEntity.badRequest().body(body);
    }
}