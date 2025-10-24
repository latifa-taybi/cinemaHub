package org.cinemaHub.repository;

import org.cinemaHub.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IRepositoryFilm extends JpaRepository<Film, Long> {
    List<Film> findByTitle(String title);
    List<Film> findByReleaseYear (Integer year);
    List<Film> findByRatingGreaterThanEqual(Double rating);
    List<Film> findByCategory_Name(String categoryName);
    List<Film> findByDirector_IdDirector(Long idDirector);
}
