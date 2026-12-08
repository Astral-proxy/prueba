package com.prueba.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prueba.demo.model.Documento;

@Repository
public interface DocumentoRepository extends JpaRepository<Documento, Long> {
}