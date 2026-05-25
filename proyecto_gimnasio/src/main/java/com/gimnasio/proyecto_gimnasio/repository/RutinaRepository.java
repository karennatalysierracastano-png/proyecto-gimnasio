package com.gimnasio.proyecto_gimnasio.repository;

import com.gimnasio.proyecto_gimnasio.model.Rutina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RutinaRepository extends JpaRepository<Rutina, Integer> {

    @Query("SELECT r FROM Rutina r WHERE " +
           "(r.generoObjetivo = :genero OR r.generoObjetivo = 'Ambos') AND " +
           "r.edadMin <= :edad AND r.edadMax >= :edad AND " +
           "r.pesoMinKg <= :peso AND r.pesoMaxKg >= :peso " +
           "ORDER BY r.nivel ASC")
    List<Rutina> findByPerfil(@Param("genero") String genero,
                               @Param("edad") int edad,
                               @Param("peso") double peso);
}