package com.mechanicapp.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "service_auto")
@NamedQueries({
    @NamedQuery(name = "ServiceAuto.findAll", query = "SELECT s FROM ServiceAuto s"),
    @NamedQuery(name = "ServiceAuto.findById", query = "SELECT s FROM ServiceAuto s WHERE s.id = :id"),
    @NamedQuery(name = "ServiceAuto.findByMarca", query = "SELECT s FROM ServiceAuto s WHERE s.marca = :marca")
})
public class ServiceAuto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nume_service", nullable = false, length = 100)
    private String numeService;

    @Column(name = "marca", nullable = false, length = 50)
    private String marca; // marca de masina pentru care e specializat

    @Column(name = "locatie", nullable = false, length = 150)
    private String locatie;

    public ServiceAuto() {
    }

    public ServiceAuto(String numeService, String marca, String locatie) {
        this.numeService = numeService;
        this.marca = marca;
        this.locatie = locatie;
    }

    public Long getId() {
        return id;
    }

    public String getNumeService() {
        return numeService;
    }

    public void setNumeService(String numeService) {
        this.numeService = numeService;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getLocatie() {
        return locatie;
    }

    public void setLocatie(String locatie) {
        this.locatie = locatie;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ServiceAuto)) return false;
        ServiceAuto that = (ServiceAuto) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
