package com.solera.kubernetes.asessment.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.solera.kubernetes.asessment.model.UsuariosModel;
import com.solera.kubernetes.asessment.repository.UsuariosRepository;

@Service
public class UsuariosService {
    private final UsuariosRepository usuariosRepository;


    public UsuariosService(UsuariosRepository usuariosRepository){
        this.usuariosRepository=usuariosRepository;
    }

    public List<UsuariosModel> listAllUsers(){
        List<UsuariosModel> usuarios = usuariosRepository.findAll();
        return usuarios;
    }

    public UsuariosModel getUserById(Long id){
        return usuariosRepository.findById(id).orElse(null);
    }

    public String postUser(UsuariosModel usuariosModel){
        UsuariosModel user = usuariosRepository.save(usuariosModel);
        return "Registeres User " + user.toString() ;        
    }
}
