package com.example.gamecatalog.controller;

import com.example.gamecatalog.dto.GameDTO;
import com.example.gamecatalog.dto.PageResponse;
import com.example.gamecatalog.entity.Game;
import com.example.gamecatalog.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameRepository gameRepository;

    @Autowired
    public GameController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @GetMapping
    public ResponseEntity<PageResponse<GameDTO>> getAllGames(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
        
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        Page<Game> gamesPage = gameRepository.findAll(pageable);
        
        Page<GameDTO> gameDTOPage = gamesPage.map(GameDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(gameDTOPage));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameDTO> getGameById(@PathVariable Long id) {
        return gameRepository.findById(id)
                .map(game -> ResponseEntity.ok(new GameDTO(game)))
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/{id}/details")
    public ResponseEntity<GameDTO> getGameDetailsById(@PathVariable Long id) {
        return gameRepository.findById(id)
                .map(game -> {
                    GameDTO gameDTO = new GameDTO(game);
                    // Additional processing for detailed view could be added here
                    // For example, loading reviews or related games
                    return ResponseEntity.ok(gameDTO);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/developer/{developerId}")
    public ResponseEntity<PageResponse<GameDTO>> getGamesByDeveloper(
            @PathVariable Long developerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
            
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        Page<Game> gamesPage = gameRepository.findByDeveloperId(developerId, pageable);
        
        Page<GameDTO> gameDTOPage = gamesPage.map(GameDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(gameDTOPage));
    }

    @GetMapping("/platform/{platformId}")
    public ResponseEntity<PageResponse<GameDTO>> getGamesByPlatform(
            @PathVariable Long platformId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
            
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        Page<Game> gamesPage = gameRepository.findByPlatformId(platformId, pageable);
        
        Page<GameDTO> gameDTOPage = gamesPage.map(GameDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(gameDTOPage));
    }

    @GetMapping("/genre/{genreId}")
    public ResponseEntity<PageResponse<GameDTO>> getGamesByGenre(
            @PathVariable Long genreId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
            
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        Page<Game> gamesPage = gameRepository.findByGenreId(genreId, pageable);
        
        Page<GameDTO> gameDTOPage = gamesPage.map(GameDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(gameDTOPage));
    }
    
    @GetMapping("/search")
    public ResponseEntity<PageResponse<GameDTO>> searchGames(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {
        
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc") ? 
            Sort.Direction.DESC : Sort.Direction.ASC;
            
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        Page<Game> gamesPage = gameRepository.findByTitleContainingIgnoreCase(keyword, pageable);
        
        Page<GameDTO> gameDTOPage = gamesPage.map(GameDTO::new);
        
        return ResponseEntity.ok(new PageResponse<>(gameDTOPage));
    }
}
