package org.cinemaHub.repository;

import org.cinemaHub.entity.Director;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRepositoryDirector extends JpaRepository<Director, Long> {
}
