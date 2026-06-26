package com.itsqmet.actividadautonoma.service;

import com.itsqmet.actividadautonoma.model.Perfil;
import com.itsqmet.actividadautonoma.repository.PerfilRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PerfilService {

    @Autowired
    private PerfilRepository perfilRepository;

    public List<Perfil> listarTodos() {
        return perfilRepository.findAll();
    }

    public Optional<Perfil> buscarPorId(Long id) {
        return perfilRepository.findById(id);
    }

    public Perfil guardar(Perfil perfil) {
        return perfilRepository.save(perfil);
    }

    public Perfil actualizar(Long id, Perfil perfil) {
        perfil.setId(id);
        return perfilRepository.save(perfil);
    }

    public void eliminar(Long id) {
        perfilRepository.deleteById(id);
    }
}