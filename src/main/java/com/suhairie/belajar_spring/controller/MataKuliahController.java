package com.suhairie.belajar_spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suhairie.belajar_spring.dto.MataKuliahDTO;
import com.suhairie.belajar_spring.model.ApiResponse;
import com.suhairie.belajar_spring.model.MataKuliah;
import com.suhairie.belajar_spring.service.MataKuliahService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/matkul")
public class MataKuliahController {

    @Autowired
    private MataKuliahService mataKuliahService;

    @GetMapping
    public ApiResponse getAll() {
        List<MataKuliahDTO> list = mataKuliahService.getAll();
        return new ApiResponse("success", "Data berhasil diambil", list);
    }

    @GetMapping("/{id}")
    public ApiResponse getById(@PathVariable Integer id) {
        return new ApiResponse("success", "Data ditemukan",
            mataKuliahService.getById(id));
    }

    @PostMapping
    public ApiResponse tambah(@Valid @RequestBody MataKuliah mataKuliah) {
        return new ApiResponse("success", "Mata kuliah berhasil ditambah",
            mataKuliahService.tambah(mataKuliah));
    }

    @PutMapping("/{id}")
    public ApiResponse update(@PathVariable Integer id,
            @Valid @RequestBody MataKuliah mataKuliah) {
        return new ApiResponse("success", "Mata kuliah berhasil diupdate",
            mataKuliahService.update(id, mataKuliah));
    }

    @DeleteMapping("/{id}")
    public ApiResponse hapus(@PathVariable Integer id) {
        mataKuliahService.hapus(id);
        return new ApiResponse("success", "Mata kuliah berhasil dihapus", null);
    }
}