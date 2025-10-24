package org.cinemaHub.service.interfaces;

import org.cinemaHub.entity.Category;
import org.cinemaHub.entity.Film;

import java.util.List;

public interface IFilmService {
    Film createFilm(Film film);
    List<Film> getAllFilms();
    Film updateFilm(Film film);
    Film getFilmById(Long id);
    void deleteFilm(Long id);
    List<Film> searchByTitle(String title);
    List<Film> searchByCategory(String categoryName);
    List<Film> searchByReleaseYear(Integer year);
    List<Film> searchByRatingMinimal(Double rating);
    List<Film> searchByIdDirector(Long idDirector);

}
