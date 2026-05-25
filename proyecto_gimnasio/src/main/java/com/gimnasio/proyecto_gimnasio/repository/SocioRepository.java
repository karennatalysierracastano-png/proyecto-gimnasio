package com.gimnasio.proyecto_gimnasio.repository;

import com.gimnasio.proyecto_gimnasio.model.Socio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SocioRepository extends JpaRepository<Socio, Integer> {
    List<Socio> findByNombreContainingIgnoreCase(String nombre);
}