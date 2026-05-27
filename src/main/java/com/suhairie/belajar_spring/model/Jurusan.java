package com.suhairie.belajar_spring.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Jurusan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Nama Jurusan Tidak Boleh Kosong")
    private String nama;

    @OneToMany(mappedBy = "jurusan", cascade = CascadeType.ALL)
    private List<Mahasiswa> mahasiswas;

    public Jurusan() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public List<Mahasiswa> getMahasiswas() { return mahasiswas; }
    public void setMahasiswas(List<Mahasiswa> mahasiswas) { this.mahasiswas = mahasiswas; }
    
}
