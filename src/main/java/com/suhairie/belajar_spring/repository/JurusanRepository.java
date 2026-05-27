package com.suhairie.belajar_spring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.suhairie.belajar_spring.model.Jurusan;

public interface JurusanRepository extends JpaRepository<Jurusan, Integer> {
}
