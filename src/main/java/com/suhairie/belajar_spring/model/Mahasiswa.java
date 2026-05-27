package com.suhairie.belajar_spring.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Mahasiswa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Nama tidak boleh kosong")
    private String nama;

    @ManyToOne
    @JoinColumn(name = "jurusan_id")
    @JsonIgnoreProperties("mahasiswas")
    @NotNull(message = "Jurusan tidak boleh kosong")
    private Jurusan jurusan;

    private String foto; 

    public Mahasiswa() {}

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public Jurusan getJurusan() { return jurusan; }
    public void setJurusan(Jurusan jurusan) { this.jurusan = jurusan; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }
}
