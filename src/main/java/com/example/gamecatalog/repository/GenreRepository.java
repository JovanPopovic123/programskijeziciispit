package com.example.gamecatalog.repository;

import com.example.gamecatalog.entity.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {
    // Add custom query methods if needed
}
