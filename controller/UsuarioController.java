package com.example.ProjetoSringboot.controller;

import com.example.ProjetoSringboot.entity.UsuarioEntity;
import com.example.ProjetoSringboot.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired // ela simplifica uma instancia
    private UsuarioRepository comandos;


    @PostMapping
    public UsuarioEntity salvarUsuario(@RequestBody UsuarioEntity usuario){
        return comandos.save(usuario);
    }

    @GetMapping
    public List<UsuarioEntity> listarUsuarios(){
        return comandos.findAll();
    }
}
