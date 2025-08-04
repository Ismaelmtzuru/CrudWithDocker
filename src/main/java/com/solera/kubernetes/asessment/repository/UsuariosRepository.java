package com.solera.kubernetes.asessment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.solera.kubernetes.asessment.model.UsuariosModel;

@Repository
public interface UsuariosRepository extends JpaRepository<UsuariosModel,Long>{
}
