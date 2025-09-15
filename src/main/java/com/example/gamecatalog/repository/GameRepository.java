package com.example.gamecatalog.repository;

import com.example.gamecatalog.entity.Game;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
    // Find games by developer ID
    Page<Game> findByDeveloperId(Long developerId, Pageable pageable);
    
    // Find games by platform ID
    Page<Game> findByPlatformId(Long platformId, Pageable pageable);
    
    // Find games by genre ID
    @Query("SELECT g FROM Game g JOIN g.genres genre WHERE genre.id = :genreId")
    Page<Game> findByGenreId(Long genreId, Pageable pageable);
    
    // Find games by title containing keyword
    Page<Game> findByTitleContainingIgnoreCase(String keyword, Pageable pageable);
}
