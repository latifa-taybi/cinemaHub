package org.cinemaHub.mapper;

import org.cinemaHub.dto.DirectorDTO;
import org.cinemaHub.entity.Director;
import org.cinemaHub.entity.Director;

public class DirectorMapper {
    public static DirectorDTO toDTO(Director director) {
        DirectorDTO dto = new DirectorDTO();
        dto.setIdDirector(director.getIdDirector());
        dto.setFirstName(director.getFirstName());
        dto.setLastName(director.getLastName());
        dto.setNationality(director.getNationality());
        dto.setBirthDate(director.getBirthDate());
        dto.setBiography(director.getBiography());
        dto.setFilms(director.getFilms());
        return dto;
    }

    public static Director toEntity(DirectorDTO dto) {
        Director director = new Director();
        director.setIdDirector(dto.getIdDirector());
        director.setFirstName(dto.getFirstName());
        director.setLastName(dto.getLastName());
        director.setNationality(dto.getNationality());
        director.setBirthDate(dto.getBirthDate());
        director.setBiography(dto.getBiography());
        director.setFilms(dto.getFilms());
        return director;
    }
}
