package com.suhairie.belajar_spring.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.validation.constraints.NotBlank;

@Entity
public class MataKuliah {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Nama mata kuliah tidak boleh kosong")
    private String nama;

    private Integer sks;

    @ManyToMany(mappedBy = "mataKuliahs")
    @JsonIgnoreProperties({"mataKuliahs", "jurusan", "foto"})
    private List<Mahasiswa> mahasiswas;

    public MataKuliah() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public Integer getSks() { return sks; }
    public void setSks(Integer sks) { this.sks = sks; }

    public List<Mahasiswa> getMahasiswas() { return mahasiswas; }
    public void setMahasiswas(List<Mahasiswa> mahasiswas) { this.mahasiswas = mahasiswas; }
}