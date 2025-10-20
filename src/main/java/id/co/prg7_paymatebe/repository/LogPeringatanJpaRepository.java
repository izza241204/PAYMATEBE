package id.co.prg7_paymatebe.repository;

import id.co.prg7_paymatebe.vo.LogPeringatan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository("LogPeringatanJpaRepository")
public interface LogPeringatanJpaRepository extends JpaRepository<LogPeringatan, Integer> {

    List<LogPeringatan> findByPenggunaIdPenggunaOrderByDikirimPadaDesc(Integer idPengguna);

    List<LogPeringatan> findByPenggunaIdPenggunaAndJenisOrderByDikirimPadaDesc(
            Integer idPengguna, String jenis);

    List<LogPeringatan> findByDikirimPadaBetweenOrderByDikirimPadaDesc(
            LocalDateTime startDate, LocalDateTime endDate);

    List<LogPeringatan> findByStatusKirimOrderByDikirimPadaDesc(String statusKirim);

    @Query("SELECT lp FROM LogPeringatan lp WHERE lp.pengguna.idPengguna = :idPengguna " +
            "AND lp.dikirimPada >= :sinceDate " +
            "ORDER BY lp.dikirimPada DESC")
    List<LogPeringatan> findByPenggunaAndSinceDate(
            @Param("idPengguna") Integer idPengguna,
            @Param("sinceDate") LocalDateTime sinceDate);
}