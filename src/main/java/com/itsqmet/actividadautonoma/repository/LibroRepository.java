package com.itsqmet.actividadautonoma.repository;

import com.itsqmet.actividadautonoma.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
}