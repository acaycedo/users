package com.devsenior.acaycedo.users.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.devsenior.acaycedo.users.document.Usuario;

public interface usuarioRepository extends MongoRepository<Usuario, String>{
    
    
}
