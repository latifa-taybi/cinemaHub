package org.cinemaHub.controller;

import org.cinemaHub.dto.DirectorDTO;
import org.cinemaHub.entity.Director;
import org.cinemaHub.mapper.DirectorMapper;
import org.cinemaHub.service.interfaces.IDirectorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/directors")
public class DirectorController {
    @Autowired
    private IDirectorService directorService;

    @GetMapping
    public List<DirectorDTO> getAllDirectors() {
        return directorService.getAllDirectors()
                .stream()
                .map(DirectorMapper::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    public DirectorDTO getDirectorById(@PathVariable Long id) {
        return DirectorMapper.toDTO(directorService.getDirectorById(id));
    }

    @PostMapping
    public DirectorDTO createDirector(@RequestBody DirectorDTO dto) {
        Director director = DirectorMapper.toEntity(dto);
        return DirectorMapper.toDTO(directorService.createDirector(director));
    }

    @PutMapping
    public DirectorDTO updateDirector(@RequestBody DirectorDTO dto){
        Director director = DirectorMapper.toEntity(dto);
        return DirectorMapper.toDTO(directorService.updateDirector(director));
    }

    @DeleteMapping("/{id}")
    public void deleteDirector(@PathVariable Long id) {
        directorService.deleteDirector(id);
    }
}
