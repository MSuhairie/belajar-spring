package com.suhairie.belajar_spring.dto;

import java.util.List;

public class MahasiswaDTO {
    private Integer id;
    private String nama;
    private String namaJurusan;
    private String foto;
    private List<String> mataKuliahs;

    public MahasiswaDTO() {}

    public MahasiswaDTO(Integer id, String nama, String namaJurusan, String foto, List<String> mataKuliahs) {
        this.id = id;
        this.nama = nama;
        this.namaJurusan = namaJurusan;
        this.foto = foto;
        this.mataKuliahs = mataKuliahs;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getNamaJurusan() { return namaJurusan; }
    public void setNamaJurusan(String namaJurusan) { this.namaJurusan = namaJurusan; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }

    public List<String> getMataKuliahs() { return mataKuliahs; }
    public void setMataKuliahs(List<String> mataKuliahs) { this.mataKuliahs = mataKuliahs; }
}