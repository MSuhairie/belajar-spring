package com.suhairie.belajar_spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suhairie.belajar_spring.exception.ResourceNotFoundException;
import com.suhairie.belajar_spring.model.ApiResponse;
import com.suhairie.belajar_spring.model.Jurusan;
import com.suhairie.belajar_spring.repository.JurusanRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/jurusan")
public class JurusanController {
    
    @Autowired
    private JurusanRepository jurusanRepository;

    @GetMapping
    public ApiResponse getAll() {
        List<Jurusan> list = jurusanRepository.findAll();
        return new ApiResponse("success", "Data berhasil diambil", list);
    }

    @GetMapping("/{id}")
    public ApiResponse getById(@PathVariable Integer id) {
        Jurusan jurusan = jurusanRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Jurusan dengan id " + id + " tidak ditemukan"));
        return new ApiResponse("success", "Data ditemukan", jurusan);
    }

    @PostMapping
    public ApiResponse tambah(@Valid @RequestBody Jurusan jurusan) {
        Jurusan saved = jurusanRepository.save(jurusan);
        return new ApiResponse("success", "Jurusan berhasil ditambah", saved);
    }

    @DeleteMapping("/{id}")
    public ApiResponse hapus(@PathVariable Integer id) {
        if (!jurusanRepository.existsById(id)) {
            throw new ResourceNotFoundException("Jurusan dengan id " + id + " tidak ditemukan");
        }
        jurusanRepository.deleteById(id);
        return new ApiResponse("success", "Jurusan berhasil dihapus", null);
    }
}
