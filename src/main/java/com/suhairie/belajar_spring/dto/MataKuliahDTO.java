package com.suhairie.belajar_spring.dto;

import java.util.List;

public class MataKuliahDTO {
    private Integer id;
    private String nama;
    private Integer sks;
    private List<String> mahasiswas; // hanya nama mahasiswa saja

    public MataKuliahDTO() {}

    public MataKuliahDTO(Integer id, String nama, Integer sks, List<String> mahasiswas) {
        this.id = id;
        this.nama = nama;
        this.sks = sks;
        this.mahasiswas = mahasiswas;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public Integer getSks() { return sks; }
    public void setSks(Integer sks) { this.sks = sks; }

    public List<String> getMahasiswas() { return mahasiswas; }
    public void setMahasiswas(List<String> mahasiswas) { this.mahasiswas = mahasiswas; }
}