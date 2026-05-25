package com.gimnasio.proyecto_gimnasio.repository;

import com.gimnasio.proyecto_gimnasio.model.InscripcionClase;
import com.gimnasio.proyecto_gimnasio.model.Socio;
import com.gimnasio.proyecto_gimnasio.model.ClaseGrupal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InscripcionRepository extends JpaRepository<InscripcionClase, Integer> {
    boolean existsBySocioAndClase(Socio socio, ClaseGrupal clase);
    List<InscripcionClase> findBySocio(Socio socio);
}