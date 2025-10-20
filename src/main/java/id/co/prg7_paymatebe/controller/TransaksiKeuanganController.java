package id.co.prg7_paymatebe.controller;

import id.co.prg7_paymatebe.service.TransaksiKeuanganService;
import id.co.prg7_paymatebe.vo.TransaksiKeuangan;
import id.co.prg7_paymatebe.vo.RekapLaporan;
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
@RequestMapping("/api/transaksi-keuangan")
public class TransaksiKeuanganController {

    @Autowired
    private TransaksiKeuanganService mTransaksiKeuanganService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getTransaksiKeuangan(@PathVariable Long id) {
        TransaksiKeuangan transaksi = mTransaksiKeuanganService.getTransaksiKeuangan(id);
        if (transaksi != null) {
            return ResponseEntity.ok(transaksi);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Transaksi Keuangan tidak ditemukan"));
        }
    }

    @GetMapping("/pengguna/{idPengguna}")
    public List<TransaksiKeuangan> getTransaksiKeuangansByPengguna(@PathVariable Integer idPengguna) {
        return mTransaksiKeuanganService.getTransaksiKeuangansByPengguna(idPengguna);
    }

    @GetMapping("/pengguna/{idPengguna}/tipe/{tipeTransaksi}")
    public List<TransaksiKeuangan> getTransaksiKeuangansByTipe(
            @PathVariable Integer idPengguna,
            @PathVariable String tipeTransaksi) {
        return mTransaksiKeuanganService.getTransaksiKeuangansByTipe(idPengguna, tipeTransaksi);
    }

    @GetMapping("/pengguna/{idPengguna}/periode")
    public List<TransaksiKeuangan> getTransaksiKeuangansByPeriode(
            @PathVariable Integer idPengguna,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        return mTransaksiKeuanganService.getTransaksiKeuangansByPeriode(idPengguna, startDate, endDate);
    }

    @GetMapping("/pengguna/{idPengguna}/bulan-tahun")
    public List<TransaksiKeuangan> getTransaksiKeuangansByBulanTahun(
            @PathVariable Integer idPengguna,
            @RequestParam Integer month,
            @RequestParam Integer year) {
        return mTransaksiKeuanganService.getTransaksiKeuangansByBulanTahun(idPengguna, month, year);
    }

    @GetMapping("/pengguna/{idPengguna}/akun/{idAkun}")
    public List<TransaksiKeuangan> getTransaksiKeuangansByAkun(
            @PathVariable Integer idPengguna,
            @PathVariable Integer idAkun) {
        return mTransaksiKeuanganService.getTransaksiKeuangansByAkun(idPengguna, idAkun);
    }

    @GetMapping("/pengguna/{idPengguna}/kategori/{idKategori}")
    public List<TransaksiKeuangan> getTransaksiKeuangansByKategori(
            @PathVariable Integer idPengguna,
            @PathVariable Integer idKategori) {
        return mTransaksiKeuanganService.getTransaksiKeuangansByKategori(idPengguna, idKategori);
    }

    @PostMapping
    public ResponseEntity<Result> saveTransaksiKeuangan(@RequestBody TransaksiKeuangan transaksiKeuanganParam) {
        try {
            TransaksiKeuangan result = mTransaksiKeuanganService.saveTransaksiKeuangan(transaksiKeuanganParam);
            return ResponseEntity.ok(new Result(200, "Transaksi Keuangan berhasil disimpan", result));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new Result(500, "Gagal menyimpan transaksi keuangan: " + e.getMessage()));
        }
    }

    @PutMapping
    public ResponseEntity<Result> updateTransaksiKeuangan(@RequestBody TransaksiKeuangan transaksiKeuanganParam) {
        boolean isSuccess = mTransaksiKeuanganService.updateTransaksiKeuangan(transaksiKeuanganParam);

        if (isSuccess) {
            return ResponseEntity.ok(new Result(200, "Transaksi Keuangan berhasil diupdate"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Transaksi Keuangan tidak ditemukan"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Result> deleteTransaksiKeuangan(@PathVariable Long id) {
        boolean isSuccess = mTransaksiKeuanganService.deleteTransaksiKeuangan(id);

        if (isSuccess) {
            return ResponseEntity.ok(new Result(200, "Transaksi Keuangan berhasil dihapus"));
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Transaksi Keuangan tidak ditemukan"));
        }
    }

    // Laporan endpoints
    @GetMapping("/pengguna/{idPengguna}/laporan/rekap")
    public List<RekapLaporan> getRekapLaporanByPengguna(@PathVariable Integer idPengguna) {
        return mTransaksiKeuanganService.getRekapLaporanByPengguna(idPengguna);
    }

    @GetMapping("/pengguna/{idPengguna}/laporan/rekap/{periode}")
    public ResponseEntity<?> getRekapLaporanByPenggunaAndPeriode(
            @PathVariable Integer idPengguna,
            @PathVariable String periode) {
        RekapLaporan rekap = mTransaksiKeuanganService.getRekapLaporanByPenggunaAndPeriode(idPengguna, periode);
        if (rekap != null) {
            return ResponseEntity.ok(rekap);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new Result(404, "Data laporan tidak ditemukan untuk periode " + periode));
        }
    }
}