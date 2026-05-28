package com.suhairie.belajar_spring.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.suhairie.belajar_spring.dto.MahasiswaDTO;
import com.suhairie.belajar_spring.exception.ResourceNotFoundException;
import com.suhairie.belajar_spring.model.Mahasiswa;
import com.suhairie.belajar_spring.model.MataKuliah;
import com.suhairie.belajar_spring.repository.MahasiswaRepository;
import com.suhairie.belajar_spring.repository.MataKuliahRepository;

@Service
public class MahasiswaService {

    @Autowired
    private MahasiswaRepository mahasiswaRepository;

    @Autowired
    private MataKuliahRepository mataKuliahRepository;

    // Daftarkan mahasiswa ke mata kuliah
    public MahasiswaDTO daftarMatkul(Integer mahasiswaId, Integer matkulId) {
        Mahasiswa mahasiswa = mahasiswaRepository.findById(mahasiswaId)
            .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa tidak ditemukan"));

        MataKuliah mataKuliah = mataKuliahRepository.findById(matkulId)
            .orElseThrow(() -> new ResourceNotFoundException("Mata kuliah tidak ditemukan"));
        
        if (mahasiswa.getMataKuliahs().contains(mataKuliah)) {
            throw new RuntimeException("Mahasiswa sudah terdaftar di mata kuliah ini!");
        }

        mahasiswa.getMataKuliahs().add(mataKuliah);
        return toDTO(mahasiswaRepository.save(mahasiswa));
    }

    // Konversi Model → DTO
    private MahasiswaDTO toDTO(Mahasiswa mahasiswa) {
        String namaJurusan = mahasiswa.getJurusan() != null 
            ? mahasiswa.getJurusan().getNama() 
            : null;

        List<String> mataKuliahs = mahasiswa.getMataKuliahs() != null
        ? mahasiswa.getMataKuliahs().stream()
            .map(m -> m.getNama())
            .collect(Collectors.toList())
        : null;
        
        return new MahasiswaDTO(
            mahasiswa.getId(),
            mahasiswa.getNama(),
            namaJurusan,
            mahasiswa.getFoto(),
            mataKuliahs
        );
    }

    // Get semua data
    public List<MahasiswaDTO> getAll() {
        return mahasiswaRepository.findAll()
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    // Get by ID
    public MahasiswaDTO getById(Integer id) {
        Mahasiswa mahasiswa = mahasiswaRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Mahasiswa dengan id " + id + " tidak ditemukan"));
        return toDTO(mahasiswa);
    }

    // Tambah data
    public MahasiswaDTO tambah(Mahasiswa mahasiswa) {
        return toDTO(mahasiswaRepository.save(mahasiswa));
    }

    // Update data
    public MahasiswaDTO update(Integer id, Mahasiswa mahasiswa) {
        if (!mahasiswaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Mahasiswa dengan id " + id + " tidak ditemukan");
        }
        mahasiswa.setId(id);
        return toDTO(mahasiswaRepository.save(mahasiswa));
    }

    // Hapus data
    public void hapus(Integer id) {
        if (!mahasiswaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Mahasiswa dengan id " + id + " tidak ditemukan");
        }
        mahasiswaRepository.deleteById(id);
    }

    // Pagination & Sorting
    public Page<MahasiswaDTO> getAllPaged(int page, int size, String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc")
            ? Sort.by(sortBy).descending()
            : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Mahasiswa> result = mahasiswaRepository.findAll(pageable);
        List<MahasiswaDTO> dtoList = result.getContent()
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
        return new PageImpl<>(dtoList, pageable, result.getTotalElements());
    }
}