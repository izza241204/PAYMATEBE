package id.co.prg7_paymatebe.repository;

import id.co.prg7_paymatebe.vo.RincianTagihan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository("RincianTagihanJpaRepository")
public interface RincianTagihanJpaRepository extends JpaRepository<RincianTagihan, Integer> {

    List<RincianTagihan> findByPenggunaIdPenggunaOrderByTanggalJatuhTempoDesc(Integer idPengguna);

    List<RincianTagihan> findByTagihanIdTagihanOrderByTanggalJatuhTempoAsc(Integer idTagihan);

    List<RincianTagihan> findByPenggunaIdPenggunaAndStatusOrderByTanggalJatuhTempoAsc(
            Integer idPengguna, String status);

    List<RincianTagihan> findByTanggalJatuhTempoAndStatus(LocalDate tanggalJatuhTempo, String status);

    List<RincianTagihan> findByTanggalJatuhTempoBetweenAndStatusOrderByTanggalJatuhTempoAsc(
            LocalDate startDate, LocalDate endDate, String status);

    @Query("SELECT rt FROM RincianTagihan rt WHERE rt.pengguna.idPengguna = :idPengguna " +
            "AND rt.tanggalJatuhTempo BETWEEN :startDate AND :endDate " +
            "ORDER BY rt.tanggalJatuhTempo ASC")
    List<RincianTagihan> findByPenggunaAndPeriode(
            @Param("idPengguna") Integer idPengguna,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate);
}