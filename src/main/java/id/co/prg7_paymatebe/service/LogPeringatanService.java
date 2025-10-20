package id.co.prg7_paymatebe.service;

import id.co.prg7_paymatebe.repository.LogPeringatanJpaRepository;
import id.co.prg7_paymatebe.vo.LogPeringatan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LogPeringatanService {

    @Qualifier("LogPeringatanJpaRepository")
    @Autowired
    private LogPeringatanJpaRepository mLogPeringatanJpaRepository;

    public LogPeringatan getLogPeringatan(Integer id) {
        return mLogPeringatanJpaRepository.findById(id).orElse(null);
    }

    public List<LogPeringatan> getLogPeringatansByPengguna(Integer idPengguna) {
        return mLogPeringatanJpaRepository.findByPenggunaIdPenggunaOrderByDikirimPadaDesc(idPengguna);
    }

    public List<LogPeringatan> getLogPeringatansByJenis(Integer idPengguna, String jenis) {
        return mLogPeringatanJpaRepository.findByPenggunaIdPenggunaAndJenisOrderByDikirimPadaDesc(idPengguna, jenis);
    }

    public List<LogPeringatan> getLogPeringatansByPeriode(LocalDateTime startDate, LocalDateTime endDate) {
        return mLogPeringatanJpaRepository.findByDikirimPadaBetweenOrderByDikirimPadaDesc(startDate, endDate);
    }

    public List<LogPeringatan> getLogPeringatansByStatus(String statusKirim) {
        return mLogPeringatanJpaRepository.findByStatusKirimOrderByDikirimPadaDesc(statusKirim);
    }

    public LogPeringatan saveLogPeringatan(LogPeringatan logPeringatan) {
        System.out.println(">>> Saving Log Peringatan: " + logPeringatan);

        // Set timestamp
        if (logPeringatan.getDikirimPada() == null) {
            logPeringatan.setDikirimPada(LocalDateTime.now());
        }

        return mLogPeringatanJpaRepository.save(logPeringatan);
    }

    public boolean updateLogPeringatan(LogPeringatan logPeringatan) {
        LogPeringatan result = mLogPeringatanJpaRepository.findById(logPeringatan.getIdPeringatan()).orElse(null);
        if (result == null) return false;

        if (StringUtils.hasLength(logPeringatan.getJenis())) {
            result.setJenis(logPeringatan.getJenis());
        }
        if (StringUtils.hasLength(logPeringatan.getPesan())) {
            result.setPesan(logPeringatan.getPesan());
        }
        if (logPeringatan.getDikirimPada() != null) {
            result.setDikirimPada(logPeringatan.getDikirimPada());
        }
        if (StringUtils.hasLength(logPeringatan.getStatusKirim())) {
            result.setStatusKirim(logPeringatan.getStatusKirim());
        }

        mLogPeringatanJpaRepository.save(result);
        return true;
    }

    public boolean deleteLogPeringatan(Integer id) {
        LogPeringatan result = mLogPeringatanJpaRepository.findById(id).orElse(null);
        if (result == null) return false;

        mLogPeringatanJpaRepository.delete(result);
        return true;
    }

    public List<LogPeringatan> getLogPeringatansByPenggunaSinceDate(Integer idPengguna, LocalDateTime sinceDate) {
        return mLogPeringatanJpaRepository.findByPenggunaAndSinceDate(idPengguna, sinceDate);
    }
}