package id.co.prg7_paymatebe.vo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "log_peringatan")
public class LogPeringatan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_peringatan")
    private Integer idPeringatan;

    @ManyToOne
    @JoinColumn(name = "id_pengguna", nullable = false)
    private Pengguna pengguna;

    @ManyToOne
    @JoinColumn(name = "id_anggaran")
    private Anggaran anggaran;

    @ManyToOne
    @JoinColumn(name = "id_kategori")
    private KategoriTransaksi kategori;

    @Column(name = "jenis")
    private String jenis;

    @Column(name = "pesan")
    private String pesan;

    @Column(name = "dikirim_pada")
    private LocalDateTime dikirimPada;

    @Column(name = "status_kirim")
    private String statusKirim = "terkirim";

    public LogPeringatan() {
    }

    public LogPeringatan(Integer idPeringatan, Pengguna pengguna, Anggaran anggaran,
                         KategoriTransaksi kategori, String jenis, String pesan,
                         LocalDateTime dikirimPada, String statusKirim) {
        this.idPeringatan = idPeringatan;
        this.pengguna = pengguna;
        this.anggaran = anggaran;
        this.kategori = kategori;
        this.jenis = jenis;
        this.pesan = pesan;
        this.dikirimPada = dikirimPada;
        this.statusKirim = statusKirim;
    }

    // Getters and Setters
    public Integer getIdPeringatan() { return idPeringatan; }
    public void setIdPeringatan(Integer idPeringatan) { this.idPeringatan = idPeringatan; }
    public Pengguna getPengguna() { return pengguna; }
    public void setPengguna(Pengguna pengguna) { this.pengguna = pengguna; }
    public Anggaran getAnggaran() { return anggaran; }
    public void setAnggaran(Anggaran anggaran) { this.anggaran = anggaran; }
    public KategoriTransaksi getKategori() { return kategori; }
    public void setKategori(KategoriTransaksi kategori) { this.kategori = kategori; }
    public String getJenis() { return jenis; }
    public void setJenis(String jenis) { this.jenis = jenis; }
    public String getPesan() { return pesan; }
    public void setPesan(String pesan) { this.pesan = pesan; }
    public LocalDateTime getDikirimPada() { return dikirimPada; }
    public void setDikirimPada(LocalDateTime dikirimPada) { this.dikirimPada = dikirimPada; }
    public String getStatusKirim() { return statusKirim; }
    public void setStatusKirim(String statusKirim) { this.statusKirim = statusKirim; }
}