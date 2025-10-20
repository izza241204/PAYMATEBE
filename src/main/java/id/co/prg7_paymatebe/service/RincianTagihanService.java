package id.co.prg7_paymatebe.service;

import id.co.prg7_paymatebe.repository.RincianTagihanJpaRepository;
import id.co.prg7_paymatebe.vo.RincianTagihan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.time.LocalDate;
import java.util.List;

@Service
public class RincianTagihanService {

    @Qualifier("RincianTagihanJpaRepository")
    @Autowired
    private RincianTagihanJpaRepository mRincianTagihanJpaRepository;

    public RincianTagihan getRincianTagihan(Integer id) {
        return mRincianTagihanJpaRepository.findById(id).orElse(null);
    }

    public List<RincianTagihan> getRincianTagihansByPengguna(Integer idPengguna) {
        return mRincianTagihanJpaRepository.findByPenggunaIdPenggunaOrderByTanggalJatuhTempoDesc(idPengguna);
    }

    public List<RincianTagihan> getRincianTagihansByTagihan(Integer idTagihan) {
        return mRincianTagihanJpaRepository.findByTagihanIdTagihanOrderByTanggalJatuhTempoAsc(idTagihan);
    }

    public List<RincianTagihan> getRincianTagihansByStatus(Integer idPengguna, String status) {
        return mRincianTagihanJpaRepository.findByPenggunaIdPenggunaAndStatusOrderByTanggalJatuhTempoAsc(
                idPengguna, status);
    }

    public List<RincianTagihan> getRincianTagihansByPeriode(Integer idPengguna, LocalDate startDate, LocalDate endDate) {
        return mRincianTagihanJpaRepository.findByPenggunaAndPeriode(idPengguna, startDate, endDate);
    }

    public RincianTagihan saveRincianTagihan(RincianTagihan rincianTagihan) {
        System.out.println(">>> Saving Rincian Tagihan: " + rincianTagihan);
        return mRincianTagihanJpaRepository.save(rincianTagihan);
    }

    public boolean updateRincianTagihan(RincianTagihan rincianTagihan) {
        RincianTagihan result = mRincianTagihanJpaRepository.findById(rincianTagihan.getIdRincian()).orElse(null);
        if (result == null) return false;

        if (StringUtils.hasLength(rincianTagihan.getPeriode())) {
            result.setPeriode(rincianTagihan.getPeriode());
        }
        if (rincianTagihan.getNominal() != null) {
            result.setNominal(rincianTagihan.getNominal());
        }
        if (rincianTagihan.getTanggalJatuhTempo() != null) {
            result.setTanggalJatuhTempo(rincianTagihan.getTanggalJatuhTempo());
        }
        if (StringUtils.hasLength(rincianTagihan.getStatus())) {
            result.setStatus(rincianTagihan.getStatus());
        }
        if (rincianTagihan.getPengingatTerkirim() != null) {
            result.setPengingatTerkirim(rincianTagihan.getPengingatTerkirim());
        }

        mRincianTagihanJpaRepository.save(result);
        return true;
    }

    public boolean deleteRincianTagihan(Integer id) {
        RincianTagihan result = mRincianTagihanJpaRepository.findById(id).orElse(null);
        if (result == null) return false;

        mRincianTagihanJpaRepository.delete(result);
        return true;
    }

    public boolean bayarRincianTagihan(Integer id) {
        RincianTagihan result = mRincianTagihanJpaRepository.findById(id).orElse(null);
        if (result == null) return false;

        result.setStatus("sudah bayar");
        mRincianTagihanJpaRepository.save(result);
        return true;
    }
}