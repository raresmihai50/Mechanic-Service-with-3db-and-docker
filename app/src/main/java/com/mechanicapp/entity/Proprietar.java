package com.mechanicapp.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "proprietari")
@NamedQueries({
    @NamedQuery(name = "Proprietar.findAll", query = "SELECT p FROM Proprietar p"),
    @NamedQuery(name = "Proprietar.findById", query = "SELECT p FROM Proprietar p WHERE p.id = :id"),
    @NamedQuery(name = "Proprietar.findByMarca", query = "SELECT p FROM Proprietar p WHERE p.marcaMasina = :marca")
})
public class Proprietar implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "marca_masina", nullable = false, length = 50)
    private String marcaMasina;

    @Column(name = "nume_masina", nullable = false, length = 100)
    private String numeMasina;

    @Column(name = "kilometrii_masina", nullable = false)
    private Integer kilometriiMasina;

    public Proprietar() {
    }

    public Proprietar(String marcaMasina, String numeMasina, Integer kilometriiMasina) {
        this.marcaMasina = marcaMasina;
        this.numeMasina = numeMasina;
        this.kilometriiMasina = kilometriiMasina;
    }

    public Long getId() {
        return id;
    }

    public String getMarcaMasina() {
        return marcaMasina;
    }

    public void setMarcaMasina(String marcaMasina) {
        this.marcaMasina = marcaMasina;
    }

    public String getNumeMasina() {
        return numeMasina;
    }

    public void setNumeMasina(String numeMasina) {
        this.numeMasina = numeMasina;
    }

    public Integer getKilometriiMasina() {
        return kilometriiMasina;
    }

    public void setKilometriiMasina(Integer kilometriiMasina) {
        this.kilometriiMasina = kilometriiMasina;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Proprietar)) return false;
        Proprietar that = (Proprietar) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
