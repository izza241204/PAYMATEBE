package id.co.prg7_paymatebe.service;

import id.co.prg7_paymatebe.repository.TransaksiKeuanganJpaRepository;
import id.co.prg7_paymatebe.vo.TransaksiKeuangan;
import id.co.prg7_paymatebe.vo.RekapLaporan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransaksiKeuanganService {

    @Qualifier("TransaksiKeuanganJpaRepository")
    @Autowired
    private TransaksiKeuanganJpaRepository mTransaksiKeuanganJpaRepository;

    public TransaksiKeuangan getTransaksiKeuangan(Long id) {
        return mTransaksiKeuanganJpaRepository.findById(id).orElse(null);
    }

    public List<TransaksiKeuangan> getTransaksiKeuangansByPengguna(Integer idPengguna) {
        return mTransaksiKeuanganJpaRepository.findByPenggunaIdPenggunaOrderByTanggalTransaksiDesc(idPengguna);
    }

    public List<TransaksiKeuangan> getTransaksiKeuangansByTipe(Integer idPengguna, String tipeTransaksi) {
        return mTransaksiKeuanganJpaRepository.findByPenggunaIdPenggunaAndTipeTransaksiOrderByTanggalTransaksiDesc(
                idPengguna, tipeTransaksi);
    }

    public List<TransaksiKeuangan> getTransaksiKeuangansByPeriode(
            Integer idPengguna, LocalDateTime startDate, LocalDateTime endDate) {
        return mTransaksiKeuanganJpaRepository.findByPenggunaIdPenggunaAndTanggalTransaksiBetweenOrderByTanggalTransaksiDesc(
                idPengguna, startDate, endDate);
    }

    public List<TransaksiKeuangan> getTransaksiKeuangansByBulanTahun(
            Integer idPengguna, Integer month, Integer year) {
        return mTransaksiKeuanganJpaRepository.findByPenggunaAndMonthYear(idPengguna, month, year);
    }

    public List<TransaksiKeuangan> getTransaksiKeuangansByAkun(Integer idPengguna, Integer idAkun) {
        return mTransaksiKeuanganJpaRepository.findByPenggunaIdPenggunaAndAkunIdAkunOrderByTanggalTransaksiDesc(
                idPengguna, idAkun);
    }

    public List<TransaksiKeuangan> getTransaksiKeuangansByKategori(Integer idPengguna, Integer idKategori) {
        return mTransaksiKeuanganJpaRepository.findByPenggunaIdPenggunaAndKategoriIdKategoriOrderByTanggalTransaksiDesc(
                idPengguna, idKategori);
    }

    public TransaksiKeuangan saveTransaksiKeuangan(TransaksiKeuangan transaksiKeuangan) {
        System.out.println(">>> Saving Transaksi Keuangan: " + transaksiKeuangan);

        // Set timestamp
        if (transaksiKeuangan.getDibuatPada() == null) {
            transaksiKeuangan.setDibuatPada(LocalDateTime.now());
        }
        transaksiKeuangan.setDiperbaruiPada(LocalDateTime.now());

        return mTransaksiKeuanganJpaRepository.save(transaksiKeuangan);
    }

    public boolean updateTransaksiKeuangan(TransaksiKeuangan transaksiKeuangan) {
        TransaksiKeuangan result = mTransaksiKeuanganJpaRepository.findById(transaksiKeuangan.getIdTransaksi()).orElse(null);
        if (result == null) return false;

        if (transaksiKeuangan.getAkun() != null) {
            result.setAkun(transaksiKeuangan.getAkun());
        }
        if (StringUtils.hasLength(transaksiKeuangan.getTipeTransaksi())) {
            result.setTipeTransaksi(transaksiKeuangan.getTipeTransaksi());
        }
        if (transaksiKeuangan.getKategori() != null) {
            result.setKategori(transaksiKeuangan.getKategori());
        }
        if (transaksiKeuangan.getNominal() != null) {
            result.setNominal(transaksiKeuangan.getNominal());
        }
        if (transaksiKeuangan.getTanggalTransaksi() != null) {
            result.setTanggalTransaksi(transaksiKeuangan.getTanggalTransaksi());
        }
        if (transaksiKeuangan.getCatatan() != null) {
            result.setCatatan(transaksiKeuangan.getCatatan());
        }

        if (StringUtils.hasLength(transaksiKeuangan.getSumberInput())) {
            result.setSumberInput(transaksiKeuangan.getSumberInput());
        }
        if (StringUtils.hasLength(transaksiKeuangan.getStatusRekonsiliasi())) {
            result.setStatusRekonsiliasi(transaksiKeuangan.getStatusRekonsiliasi());
        }

        result.setDiperbaruiPada(LocalDateTime.now());
        mTransaksiKeuanganJpaRepository.save(result);
        return true;
    }

    public boolean deleteTransaksiKeuangan(Long id) {
        TransaksiKeuangan result = mTransaksiKeuanganJpaRepository.findById(id).orElse(null);
        if (result == null) return false;

        mTransaksiKeuanganJpaRepository.delete(result);
        return true;
    }

    // Laporan methods
    public List<RekapLaporan> getRekapLaporanByPengguna(Integer idPengguna) {
        return mTransaksiKeuanganJpaRepository.findRekapLaporanByPengguna(idPengguna);
    }

    public RekapLaporan getRekapLaporanByPenggunaAndPeriode(Integer idPengguna, String periode) {
        return mTransaksiKeuanganJpaRepository.findRekapLaporanByPenggunaAndPeriode(idPengguna, periode);
    }
}