package com.suhairie.belajar_spring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.suhairie.belajar_spring.dto.MahasiswaDTO;
import com.suhairie.belajar_spring.model.ApiResponse;
import com.suhairie.belajar_spring.model.Mahasiswa;
import com.suhairie.belajar_spring.service.MahasiswaService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/mahasiswa")
public class MahasiswaController {

    @Autowired
    private MahasiswaService mahasiswaService;

    @GetMapping
    public ApiResponse getAll() {
        List<MahasiswaDTO> list = mahasiswaService.getAll();
        return new ApiResponse("success", "Data berhasil diambil", list);
    }

    @GetMapping("/{id}")
    public ApiResponse getById(@PathVariable Integer id) {
        return new ApiResponse("success", "Data ditemukan", mahasiswaService.getById(id));
    }

    @PostMapping
    public ApiResponse tambah(@Valid @RequestBody Mahasiswa mahasiswa) {
        return new ApiResponse("success", "Data Berhasil ditambah", mahasiswaService.tambah(mahasiswa));
    }

    @PutMapping("/{id}")
    public ApiResponse update(@PathVariable Integer id, @Valid @RequestBody Mahasiswa mahasiswa) {
        return new ApiResponse("success", "Data berhasil diupdate", mahasiswaService.update(id, mahasiswa));
    }

    @DeleteMapping("/{id}")
    public ApiResponse hapus(@PathVariable Integer id) {
        mahasiswaService.hapus(id);
        return new ApiResponse("success", "Data berhasil dihapus", null);
    }

    @GetMapping("/page")
    public ApiResponse getAllPaged(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction
    ) {
        Page<MahasiswaDTO> result = mahasiswaService.getAllPaged(page, size, sortBy, direction);
        return new ApiResponse("success", "Data berhasil diambil", result);
    }

    @PostMapping("/{mahasiswaId}/matkul/{matkulId}")
    public ApiResponse daftarMatkul(
            @PathVariable Integer mahasiswaId,
            @PathVariable Integer matkulId) {
        return new ApiResponse("success", "Berhasil daftar mata kuliah",
            mahasiswaService.daftarMatkul(mahasiswaId, matkulId));
    }
}
