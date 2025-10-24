package org.cinemaHub.repository;

import org.cinemaHub.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRepositoryCategory extends JpaRepository<Category, Long> {

}
