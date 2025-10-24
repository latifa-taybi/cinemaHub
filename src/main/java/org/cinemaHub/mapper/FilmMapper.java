package org.cinemaHub.mapper;

import org.cinemaHub.dto.FilmDTO;
import org.cinemaHub.entity.Category;
import org.cinemaHub.entity.Director;
import org.cinemaHub.entity.Film;

public class FilmMapper {
    public static FilmDTO toDTO(Film film) {
        FilmDTO dto = new FilmDTO();
        dto.setIdFilm(film.getIdFilm());
        dto.setTitle(film.getTitle());
        dto.setReleaseYear(film.getReleaseYear());
        dto.setDuration(film.getDuration());
        dto.setSynopsis(film.getSynopsis());
        dto.setRating(film.getRating());
        return dto;
    }

    public static Film toEntity(FilmDTO dto) {
        Film film = new Film();
        film.setIdFilm(dto.getIdFilm());
        film.setTitle(dto.getTitle());
        film.setReleaseYear(dto.getReleaseYear());
        film.setDuration(dto.getDuration());
        film.setSynopsis(dto.getSynopsis());
        film.setRating(dto.getRating());
        return film;
    }
}
