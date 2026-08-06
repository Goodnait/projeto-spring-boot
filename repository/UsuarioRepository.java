package com.example.ProjetoSringboot.repository;

import com.example.ProjetoSringboot.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {
}
