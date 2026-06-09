package com.saberpro.repository;

import com.saberpro.model.Resultado;
import com.saberpro.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ResultadoRepository extends JpaRepository<Resultado, Long> {
    List<Resultado> findByEstudiante(Estudiante estudiante);
}