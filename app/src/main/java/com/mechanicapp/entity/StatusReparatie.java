package com.mechanicapp.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "status_reparatie")
@NamedQueries({
    @NamedQuery(name = "StatusReparatie.findAll", query = "SELECT s FROM StatusReparatie s"),
    @NamedQuery(name = "StatusReparatie.findById", query = "SELECT s FROM StatusReparatie s WHERE s.id = :id")
})
public class StatusReparatie implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "status_seq")
    @SequenceGenerator(name = "status_seq", sequenceName = "status_seq", allocationSize = 1)
    private Long id;

    @Column(name = "id_proprietar", nullable = false)
    private Long idProprietar;

    @Column(name = "nume_masina", nullable = false, length = 100)
    private String numeMasina;

    @Column(name = "marca_masina", nullable = false, length = 50)
    private String marcaMasina;

    @Column(name = "kilometrii", nullable = false)
    private Integer kilometrii;

    @Column(name = "id_service_auto", nullable = false)
    private Long idServiceAuto;

    @Column(name = "nume_service", nullable = false, length = 100)
    private String numeService;

    @Column(name = "locatie_service", nullable = false, length = 150)
    private String locatieService;

    @Column(name = "status_reparatie", nullable = false, length = 30)
    private String statusReparatie; // "REPARATA" / "IN_ASTEPTARE"

    @Column(name = "data_programare", nullable = false)
    private LocalDateTime dataProgramare;

    public StatusReparatie() {
        this.dataProgramare = LocalDateTime.now();
        this.statusReparatie = "IN_ASTEPTARE";
    }

    // getters / setters ...

    public Long getId() { return id; }

    public Long getIdProprietar() { return idProprietar; }
    public void setIdProprietar(Long idProprietar) { this.idProprietar = idProprietar; }

    public String getNumeMasina() { return numeMasina; }
    public void setNumeMasina(String numeMasina) { this.numeMasina = numeMasina; }

    public String getMarcaMasina() { return marcaMasina; }
    public void setMarcaMasina(String marcaMasina) { this.marcaMasina = marcaMasina; }

    public Integer getKilometrii() { return kilometrii; }
    public void setKilometrii(Integer kilometrii) { this.kilometrii = kilometrii; }

    public Long getIdServiceAuto() { return idServiceAuto; }
    public void setIdServiceAuto(Long idServiceAuto) { this.idServiceAuto = idServiceAuto; }

    public String getNumeService() { return numeService; }
    public void setNumeService(String numeService) { this.numeService = numeService; }

    public String getLocatieService() { return locatieService; }
    public void setLocatieService(String locatieService) { this.locatieService = locatieService; }

    public String getStatusReparatie() { return statusReparatie; }
    public void setStatusReparatie(String statusReparatie) { this.statusReparatie = statusReparatie; }

    public LocalDateTime getDataProgramare() { return dataProgramare; }
    public void setDataProgramare(LocalDateTime dataProgramare) { this.dataProgramare = dataProgramare; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StatusReparatie)) return false;
        StatusReparatie that = (StatusReparatie) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
