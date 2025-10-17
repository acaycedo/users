package com.devsenior.acaycedo.users.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.acaycedo.users.document.Usuario;
import com.devsenior.acaycedo.users.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@RestController
@RequestMapping("/api/usuarios")


public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    @GetMapping
    public List<Usuario> getAllUsuarios(){
        return usuarioRepository.findAll();
    } 


    
}