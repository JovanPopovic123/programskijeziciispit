package com.example.gamecatalog.controller;

import com.example.gamecatalog.dto.GenreDTO;
import com.example.gamecatalog.dto.PageResponse;
import com.example.gamecatalog.entity.Genre;
import com.example.gamecatalog.repository.GenreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/genres")
public class GenreController {

    @Autowired
    private GenreRepository genreRepository;

    @GetMapping
    public ResponseEntity<PageResponse<GenreDTO>> getAllGenres(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Page<Genre> genrePage = genreRepository.findAll(PageRequest.of(page, size));
        Page<GenreDTO> genreDTOPage = genrePage.map(GenreDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(genreDTOPage));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GenreDTO> getGenreById(@PathVariable Long id) {
        return genreRepository.findById(id)
                .map(GenreDTO::new)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
