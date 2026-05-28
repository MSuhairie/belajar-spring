package com.suhairie.belajar_spring.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.suhairie.belajar_spring.dto.MataKuliahDTO;
import com.suhairie.belajar_spring.exception.ResourceNotFoundException;
import com.suhairie.belajar_spring.model.MataKuliah;
import com.suhairie.belajar_spring.repository.MataKuliahRepository;

@Service
public class MataKuliahService {

    @Autowired
    private MataKuliahRepository mataKuliahRepository;

    // Konversi Model → DTO
    private MataKuliahDTO toDTO(MataKuliah mataKuliah) {
        List<String> mahasiswas = mataKuliah.getMahasiswas() != null
            ? mataKuliah.getMahasiswas().stream()
                .map(m -> m.getNama())
                .collect(Collectors.toList())
            : null;

        return new MataKuliahDTO(
            mataKuliah.getId(),
            mataKuliah.getNama(),
            mataKuliah.getSks(),
            mahasiswas
        );
    }

    public List<MataKuliahDTO> getAll() {
        return mataKuliahRepository.findAll()
            .stream()
            .map(this::toDTO)
            .collect(Collectors.toList());
    }

    public MataKuliahDTO getById(Integer id) {
        MataKuliah mataKuliah = mataKuliahRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Mata kuliah dengan id " + id + " tidak ditemukan"));
        return toDTO(mataKuliah);
    }

    public MataKuliahDTO tambah(MataKuliah mataKuliah) {
        return toDTO(mataKuliahRepository.save(mataKuliah));
    }

    public MataKuliahDTO update(Integer id, MataKuliah mataKuliah) {
        if (!mataKuliahRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                "Mata kuliah dengan id " + id + " tidak ditemukan");
        }
        mataKuliah.setId(id);
        return toDTO(mataKuliahRepository.save(mataKuliah));
    }

    public void hapus(Integer id) {
        if (!mataKuliahRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                "Mata kuliah dengan id " + id + " tidak ditemukan");
        }
        mataKuliahRepository.deleteById(id);
    }
}