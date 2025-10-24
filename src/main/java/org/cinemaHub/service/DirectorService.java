package org.cinemaHub.service;

import org.cinemaHub.entity.Director;
import org.cinemaHub.exceptions.DirectorNotFound;
import org.cinemaHub.repository.IRepositoryDirector;
import org.cinemaHub.service.interfaces.IDirectorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DirectorService implements IDirectorService {

    @Autowired
    private IRepositoryDirector directorRepository;

    @Override
    public Director createDirector(Director director) {
        return directorRepository.save(director);
    }

    @Override
    public List<Director> getAllDirectors() {
        return directorRepository.findAll();
    }

    @Override
    public Director updateDirector(Director director){
        Director existingDirector = directorRepository.findById(director.getIdDirector()).orElse(null);
        if (existingDirector == null) {
            throw new DirectorNotFound("director introuvable");
        }

        return directorRepository.save(director);
    }

    @Override
    public Director getDirectorById(Long id) {
        return directorRepository.findById(id).orElseThrow(() -> new DirectorNotFound("directeur non trouve"));
    }

    @Override
    public void deleteDirector(Long id) {
        directorRepository.deleteById(id);
    }
}
