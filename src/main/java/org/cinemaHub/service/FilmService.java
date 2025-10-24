package org.cinemaHub.service;

import jakarta.persistence.EntityNotFoundException;
import org.cinemaHub.entity.Category;
import org.cinemaHub.entity.Film;
import org.cinemaHub.exceptions.DurationInvalid;
import org.cinemaHub.exceptions.FilmNotFound;
import org.cinemaHub.exceptions.RatingInvalid;
import org.cinemaHub.exceptions.ReleaseYearInvalid;
import org.cinemaHub.repository.IRepositoryFilm;
import org.cinemaHub.service.interfaces.IFilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FilmService implements IFilmService {

    @Autowired
    private IRepositoryFilm filmRepository;

    @Override
    public Film createFilm(Film film) {
        if (film.getRating() < 0 || film.getRating() > 10) {
            throw new RatingInvalid("la note doit etre compris entre 0 et 10");
        }
        if (film.getReleaseYear() > LocalDate.now().getYear()) {
            throw new ReleaseYearInvalid("l'annee de sortie est invalid ");
        }
        if (film.getDuration() <= 0) {
            throw new DurationInvalid("la duree doit etre positif");
        }
        return filmRepository.save(film);
    }

    @Override
    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }

    @Override
    public Film updateFilm(Film film){
        Film existingFilm = filmRepository.findById(film.getIdFilm()).orElse(null);

        if (existingFilm == null) {
            throw new FilmNotFound("Film avec ID introuvable");
        }

        return filmRepository.save(film);
    }

    @Override
    public Film getFilmById(Long id) {
        return filmRepository.findById(id)
                .orElseThrow(() -> new FilmNotFound("Film non trouvé"));
    }

    @Override
    public void deleteFilm(Long id) {
        filmRepository.deleteById(id);
    }

    @Override
    public List<Film> searchByTitle(String title) {
        return filmRepository.findByTitle(title);
    }

    @Override
    public List<Film> searchByCategory(String categoryName) {
        return filmRepository.findByCategory_Name(categoryName);
    }

    @Override
    public List<Film> searchByReleaseYear(Integer year) {
        return filmRepository.findByReleaseYear(year);
    }

    @Override
    public List<Film> searchByRatingMinimal(Double rating) {
        return filmRepository.findByRatingGreaterThanEqual(rating);
    }

    @Override
    public List<Film> searchByIdDirector(Long idDirector){
        return filmRepository.findByDirector_IdDirector(idDirector);
    }



}

