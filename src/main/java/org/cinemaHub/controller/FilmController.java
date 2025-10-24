package org.cinemaHub.controller;

import org.cinemaHub.dto.FilmDTO;
import org.cinemaHub.entity.Film;
import org.cinemaHub.mapper.FilmMapper;
import org.cinemaHub.service.interfaces.IFilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/films")
public class FilmController {

    @Autowired
    private IFilmService filmService;

    @GetMapping
    public List<FilmDTO> getAllFilms() {
        return filmService.getAllFilms()
                .stream()
                .map(FilmMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public FilmDTO getFilmById(@PathVariable Long id) {
        return FilmMapper.toDTO(filmService.getFilmById(id));
    }

    @PostMapping
    public FilmDTO createFilm(@RequestBody FilmDTO dto) {
        Film film = FilmMapper.toEntity(dto);
        return FilmMapper.toDTO(filmService.createFilm(film));
    }

    @PutMapping
    public FilmDTO updateFilm(@RequestBody FilmDTO dto){
        Film film = FilmMapper.toEntity(dto);
        return FilmMapper.toDTO(filmService.updateFilm(film));
    }

    @DeleteMapping("/{id}")
    public void deleteFilm(@PathVariable Long id) {
        filmService.deleteFilm(id);
    }

    @GetMapping("/search/title")
    public List<FilmDTO> searchByTitle(@RequestParam String title) {
        return filmService.searchByTitle(title)
                .stream()
                .map(FilmMapper::toDTO)
                .toList();
    }

    @GetMapping("/search/category")
    public List<FilmDTO> searchByCategory(@RequestParam String category) {
        return filmService.searchByCategory(category)
                .stream()
                .map(FilmMapper::toDTO)
                .toList();
    }

    @GetMapping("/search/year")
    public List<FilmDTO> searchByReleaseYear(@RequestParam Integer year) {
        return filmService.searchByReleaseYear(year)
                .stream()
                .map(FilmMapper::toDTO)
                .toList();
    }

    @GetMapping("/search/rating")
    public List<FilmDTO> searchByRatingMinimal(@RequestParam Double rating) {
        return filmService.searchByRatingMinimal(rating)
                .stream()
                .map(FilmMapper::toDTO)
                .toList();
    }

    @GetMapping("/search/director")
    public List<FilmDTO> searchByIdDirector(@RequestParam Long idDirector) {
        return filmService.searchByIdDirector(idDirector)
                .stream()
                .map(FilmMapper::toDTO)
                .toList();
    }
}
