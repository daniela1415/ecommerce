package com.ecommerce.auth.infraestructure.driver_adapter.jpa_repository;

import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioDataJpaRepository extends JpaRepository <UsuarioData, Long> {
//se utiliza los repositorios para la consulta de la BD
    //puertos
    //fyndByEmail=consulta de busqueda para que JPA lo reconozca
    Optional<UsuarioData> findByEmail(String email);
}
