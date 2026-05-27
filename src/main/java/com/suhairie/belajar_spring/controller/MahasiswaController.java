package com.suhairie.belajar_spring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.suhairie.belajar_spring.exception.ResourceNotFoundException;
import com.suhairie.belajar_spring.model.ApiResponse;
import com.suhairie.belajar_spring.model.Mahasiswa;
import com.suhairie.belajar_spring.repository.MahasiswaRepository;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
    private MahasiswaRepository mahasiswaRepository;

    @GetMapping
    public ApiResponse getAll() {
        List<Mahasiswa> list = mahasiswaRepository.findAll();
        return new ApiResponse("success", "Data berhasil diambil", list);
    }

    @GetMapping("/{id}")
    public ApiResponse getById(@PathVariable Integer id) {
        Mahasiswa mahasiswa = mahasiswaRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Mahasiswa dengan id " + id + " tidak ditemukan"));
        return new ApiResponse("success", "Data ditemukan", mahasiswa);
    }

    @PostMapping
    public ApiResponse tambah(@Valid @RequestBody Mahasiswa mahasiswa) {
        Mahasiswa saved = mahasiswaRepository.save(mahasiswa);
        return new ApiResponse("success", "Data Berhasil ditambah", saved);
    }

    @PutMapping("/{id}")
    public ApiResponse update(@PathVariable Integer id, @Valid @RequestBody Mahasiswa mahasiswa) {
        if (!mahasiswaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Mahasiswa dengan id " + id + " tidak ditemukan");
        }
        mahasiswa.setId(id);
        Mahasiswa updated = mahasiswaRepository.save(mahasiswa);
        return new ApiResponse("success", "Data berhasil diupdate", updated);
    }

    @DeleteMapping("/{id}")
    public ApiResponse hapus(@PathVariable Integer id) {
        if (!mahasiswaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Mahasiswa dengan id " + id + " tidak ditemukan");
        }
        mahasiswaRepository.deleteById(id);
        return new ApiResponse("success", "Data berhasil dihapus", null);
    }

    @GetMapping("/page")
    public ApiResponse getAllPaged(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size,
        @RequestParam(defaultValue = "id") String sortBy,
        @RequestParam(defaultValue = "asc") String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc") 
            ? Sort.by(sortBy).descending() 
            : Sort.by(sortBy).ascending();
        
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Mahasiswa> result = mahasiswaRepository.findAll(pageable);

        return new ApiResponse("success", "Data berhasil diambil", result);
    }
}
