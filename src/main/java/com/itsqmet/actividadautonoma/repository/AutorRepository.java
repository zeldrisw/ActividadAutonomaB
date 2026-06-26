package com.itsqmet.actividadautonoma.repository;


import com.itsqmet.actividadautonoma.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
}