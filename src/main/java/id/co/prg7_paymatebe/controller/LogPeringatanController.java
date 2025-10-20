package id.co.prg7_paymatebe.controller;

import id.co.prg7_paymatebe.service.LogPeringatanService;
import id.co.prg7_paymatebe.vo.LogPeringatan;
import id.co.prg7_paymatebe.vo.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/log-peringatan")
public class LogPeringatanController {

    @Autowired
    private LogPeringatanService mLogPeringatanService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getLogPeringatan(@PathVariable Integer id) {
        LogPeringatan log = mLogPeringatanService.getLogPeringatan(id);
        if (log != null) {
            return ResponseEntity.ok(log);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Log Peringatan tidak ditemukan"));
        }
    }

    @GetMapping("/pengguna/{idPengguna}")
    public List<LogPeringatan> getLogPeringatansByPengguna(@PathVariable Integer idPengguna) {
        return mLogPeringatanService.getLogPeringatansByPengguna(idPengguna);
    }

    @GetMapping("/pengguna/{idPengguna}/jenis/{jenis}")
    public List<LogPeringatan> getLogPeringatansByJenis(
            @PathVariable Integer idPengguna,
            @PathVariable String jenis) {
        return mLogPeringatanService.getLogPeringatansByJenis(idPengguna, jenis);
    }

    @GetMapping("/periode")
    public List<LogPeringatan> getLogPeringatansByPeriode(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return mLogPeringatanService.getLogPeringatansByPeriode(startDate, endDate);
    }

    @GetMapping("/status/{statusKirim}")
    public List<LogPeringatan> getLogPeringatansByStatus(@PathVariable String statusKirim) {
        return mLogPeringatanService.getLogPeringatansByStatus(statusKirim);
    }

    @GetMapping("/pengguna/{idPengguna}/since")
    public List<LogPeringatan> getLogPeringatansByPenggunaSinceDate(
            @PathVariable Integer idPengguna,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime sinceDate) {
        return mLogPeringatanService.getLogPeringatansByPenggunaSinceDate(idPengguna, sinceDate);
    }

    @PostMapping
    public ResponseEntity<Result> saveLogPeringatan(@RequestBody LogPeringatan logPeringatanParam) {
        try {
            LogPeringatan result = mLogPeringatanService.saveLogPeringatan(logPeringatanParam);
            return ResponseEntity.ok(new Result(200, "Log Peringatan berhasil disimpan", result));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new Result(500, "Gagal menyimpan log peringatan: " + e.getMessage()));
        }
    }

    @PutMapping
    public ResponseEntity<Result> updateLogPeringatan(@RequestBody LogPeringatan logPeringatanParam) {
        boolean isSuccess = mLogPeringatanService.updateLogPeringatan(logPeringatanParam);

        if (isSuccess) {
            return ResponseEntity.ok(new Result(200, "Log Peringatan berhasil diupdate"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Log Peringatan tidak ditemukan"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Result> deleteLogPeringatan(@PathVariable Integer id) {
        boolean isSuccess = mLogPeringatanService.deleteLogPeringatan(id);

        if (isSuccess) {
            return ResponseEntity.ok(new Result(200, "Log Peringatan berhasil dihapus"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Log Peringatan tidak ditemukan"));
        }
    }
}