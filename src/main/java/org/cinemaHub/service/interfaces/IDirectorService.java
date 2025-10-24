package org.cinemaHub.service.interfaces;

import org.cinemaHub.entity.Director;

import java.util.List;

public interface IDirectorService {
    Director createDirector(Director director);
    List<Director> getAllDirectors();
    Director updateDirector(Director director);
    Director getDirectorById(Long id);
    void deleteDirector(Long id);
}
