package id.co.prg7_paymatebe.service;

import id.co.prg7_paymatebe.repository.TagihanJpaRepository;
import id.co.prg7_paymatebe.vo.Tagihan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.List;

@Service
public class TagihanService {

    @Qualifier("TagihanJpaRepository")
    @Autowired
    private TagihanJpaRepository mTagihanJpaRepository;

    public Tagihan getTagihan(Integer id) {
        return mTagihanJpaRepository.findById(id).orElse(null);
    }

    public List<Tagihan> getTagihansByPengguna(Integer idPengguna) {
        return mTagihanJpaRepository.findByPenggunaIdPenggunaOrderByIdTagihanAsc(idPengguna);
    }

    public List<Tagihan> getTagihansAktifByPengguna(Integer idPengguna) {
        return mTagihanJpaRepository.findByPenggunaIdPenggunaAndStatusOrderByTanggalJatuhTempoAsc(idPengguna, "aktif");
    }

    public Tagihan saveTagihan(Tagihan tagihan) {
        System.out.println(">>> Saving Tagihan: " + tagihan);
        return mTagihanJpaRepository.save(tagihan);
    }

    public boolean updateTagihan(Tagihan tagihan) {
        Tagihan result = mTagihanJpaRepository.findById(tagihan.getIdTagihan()).orElse(null);
        if (result == null) return false;

        if (StringUtils.hasLength(tagihan.getNamaTagihan())) {
            result.setNamaTagihan(tagihan.getNamaTagihan());
        }
        if (tagihan.getNominal() != null) {
            result.setNominal(tagihan.getNominal());
        }
        if (tagihan.getTanggalJatuhTempo() != null) {
            result.setTanggalJatuhTempo(tagihan.getTanggalJatuhTempo());
        }
        if (StringUtils.hasLength(tagihan.getTipePerulangan())) {
            result.setTipePerulangan(tagihan.getTipePerulangan());
        }
        if (tagihan.getTerakhirDikirim() != null) {
            result.setTerakhirDikirim(tagihan.getTerakhirDikirim());
        }
        if (StringUtils.hasLength(tagihan.getStatus())) {
            result.setStatus(tagihan.getStatus());
        }

        mTagihanJpaRepository.save(result);
        return true;
    }

    public boolean deleteTagihan(Integer id) {
        Tagihan result = mTagihanJpaRepository.findById(id).orElse(null);
        if (result == null) return false;

        mTagihanJpaRepository.delete(result);
        return true;
    }
}