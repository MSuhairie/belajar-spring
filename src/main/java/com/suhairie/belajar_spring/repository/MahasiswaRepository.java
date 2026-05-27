package com.suhairie.belajar_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suhairie.belajar_spring.model.Mahasiswa;

public interface MahasiswaRepository extends JpaRepository<Mahasiswa, Integer> {
    
}
