package id.co.prg7_paymatebe.controller;

import id.co.prg7_paymatebe.service.RincianTagihanService;
import id.co.prg7_paymatebe.vo.RincianTagihan;
import id.co.prg7_paymatebe.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/rincian-tagihan")
public class RincianTagihanController {

    @Autowired
    private RincianTagihanService mRincianTagihanService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getRincianTagihan(@PathVariable Integer id) {
        RincianTagihan rincian = mRincianTagihanService.getRincianTagihan(id);
        if (rincian != null) {
            return ResponseEntity.ok(rincian);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Rincian Tagihan tidak ditemukan"));
        }
    }

    @GetMapping("/pengguna/{idPengguna}")
    public List<RincianTagihan> getRincianTagihansByPengguna(@PathVariable Integer idPengguna) {
        return mRincianTagihanService.getRincianTagihansByPengguna(idPengguna);
    }

    @GetMapping("/tagihan/{idTagihan}")
    public List<RincianTagihan> getRincianTagihansByTagihan(@PathVariable Integer idTagihan) {
        return mRincianTagihanService.getRincianTagihansByTagihan(idTagihan);
    }

    @GetMapping("/pengguna/{idPengguna}/status/{status}")
    public List<RincianTagihan> getRincianTagihansByStatus(
            @PathVariable Integer idPengguna,
            @PathVariable String status) {
        return mRincianTagihanService.getRincianTagihansByStatus(idPengguna, status);
    }

    @GetMapping("/pengguna/{idPengguna}/periode")
    public List<RincianTagihan> getRincianTagihansByPeriode(
            @PathVariable Integer idPengguna,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return mRincianTagihanService.getRincianTagihansByPeriode(idPengguna, startDate, endDate);
    }

    @PostMapping
    public ResponseEntity<Result> saveRincianTagihan(@RequestBody RincianTagihan rincianTagihanParam) {
        try {
            RincianTagihan result = mRincianTagihanService.saveRincianTagihan(rincianTagihanParam);
            return ResponseEntity.ok(new Result(200, "Rincian Tagihan berhasil disimpan", result));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new Result(500, "Gagal menyimpan rincian tagihan: " + e.getMessage()));
        }
    }

    @PutMapping
    public ResponseEntity<Result> updateRincianTagihan(@RequestBody RincianTagihan rincianTagihanParam) {
        boolean isSuccess = mRincianTagihanService.updateRincianTagihan(rincianTagihanParam);

        if (isSuccess) {
            return ResponseEntity.ok(new Result(200, "Rincian Tagihan berhasil diupdate"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Rincian Tagihan tidak ditemukan"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Result> deleteRincianTagihan(@PathVariable Integer id) {
        boolean isSuccess = mRincianTagihanService.deleteRincianTagihan(id);

        if (isSuccess) {
            return ResponseEntity.ok(new Result(200, "Rincian Tagihan berhasil dihapus"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Rincian Tagihan tidak ditemukan"));
        }
    }

    @PutMapping("/{id}/bayar")
    public ResponseEntity<Result> bayarRincianTagihan(@PathVariable Integer id) {
        boolean isSuccess = mRincianTagihanService.bayarRincianTagihan(id);

        if (isSuccess) {
            return ResponseEntity.ok(new Result(200, "Rincian Tagihan berhasil dibayar"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Rincian Tagihan tidak ditemukan"));
        }
    }
}