package id.co.prg7_paymatebe.vo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "rincian_tagihan")
public class RincianTagihan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rincian")
    private Integer idRincian;

    @ManyToOne
    @JoinColumn(name = "id_tagihan", nullable = false)
    private Tagihan tagihan;

    @ManyToOne
    @JoinColumn(name = "id_pengguna", nullable = false)
    private Pengguna pengguna;

    @Column(name = "periode")
    private String periode;

    @Column(name = "nominal")
    private BigDecimal nominal;

    @Column(name = "tanggal_jatuh_tempo")
    private LocalDate tanggalJatuhTempo;

    @Column(name = "status")
    private String status = "belum bayar";

    @Column(name = "pengingat_terkirim")
    private Boolean pengingatTerkirim = false;

    public RincianTagihan() {
    }

    public RincianTagihan(Integer idRincian, Tagihan tagihan, Pengguna pengguna, String periode,
                          BigDecimal nominal, LocalDate tanggalJatuhTempo, String status,
                          Boolean pengingatTerkirim) {
        this.idRincian = idRincian;
        this.tagihan = tagihan;
        this.pengguna = pengguna;
        this.periode = periode;
        this.nominal = nominal;
        this.tanggalJatuhTempo = tanggalJatuhTempo;
        this.status = status;
        this.pengingatTerkirim = pengingatTerkirim;
    }

    // Getters and Setters
    public Integer getIdRincian() { return idRincian; }
    public void setIdRincian(Integer idRincian) { this.idRincian = idRincian; }
    public Tagihan getTagihan() { return tagihan; }
    public void setTagihan(Tagihan tagihan) { this.tagihan = tagihan; }
    public Pengguna getPengguna() { return pengguna; }
    public void setPengguna(Pengguna pengguna) { this.pengguna = pengguna; }
    public String getPeriode() { return periode; }
    public void setPeriode(String periode) { this.periode = periode; }
    public BigDecimal getNominal() { return nominal; }
    public void setNominal(BigDecimal nominal) { this.nominal = nominal; }
    public LocalDate getTanggalJatuhTempo() { return tanggalJatuhTempo; }
    public void setTanggalJatuhTempo(LocalDate tanggalJatuhTempo) { this.tanggalJatuhTempo = tanggalJatuhTempo; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Boolean getPengingatTerkirim() { return pengingatTerkirim; }
    public void setPengingatTerkirim(Boolean pengingatTerkirim) { this.pengingatTerkirim = pengingatTerkirim; }
}