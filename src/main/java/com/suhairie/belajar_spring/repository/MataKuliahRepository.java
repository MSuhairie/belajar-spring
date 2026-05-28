package com.suhairie.belajar_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.suhairie.belajar_spring.model.MataKuliah;

public interface MataKuliahRepository extends JpaRepository<MataKuliah, Integer> {
}