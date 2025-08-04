package com.solera.kubernetes.asessment.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.solera.kubernetes.asessment.model.UsuariosModel;
import com.solera.kubernetes.asessment.service.UsuariosService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/users")
public class Controller {

    private final UsuariosService usuariosService;

    public Controller(UsuariosService usuariosService){
        this.usuariosService = usuariosService;
    }

    @GetMapping("/all")
    public ResponseEntity<List<UsuariosModel>> getMethodName() {
        List<UsuariosModel> usuarios = usuariosService.listAllUsers();
        if(usuarios.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuarios);
    }
    
    @GetMapping("/user/{id}")
    public ResponseEntity<UsuariosModel> getMethodName(@PathVariable Long id) {
        UsuariosModel usuario = usuariosService.getUserById(id);
        if(usuario != null){
            return ResponseEntity.ok(usuario);
        }else{
            return ResponseEntity.notFound().build();
        }
    }
    
    @PostMapping("/user")
    public ResponseEntity<String> createUser(@RequestBody UsuariosModel usuario) {
        usuariosService.postUser(usuario);
        return ResponseEntity.ok("User Created");
    }
    


}
