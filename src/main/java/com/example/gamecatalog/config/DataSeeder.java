package com.example.gamecatalog.config;

import com.example.gamecatalog.entity.*;
import com.example.gamecatalog.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.*;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private GameRepository gameRepository;
    
    @Autowired
    private DeveloperRepository developerRepository;
    
    @Autowired
    private PlatformRepository platformRepository;
    
    @Autowired
    private GenreRepository genreRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists
        if (gameRepository.count() > 0) {
            System.out.println("Data already seeded");
            return;
        }
        
        // Seed roles
        seedRoles();
        
        // Seed users
        seedUsers();
        
        // Seed developers
        List<Developer> developers = seedDevelopers();
        
        // Seed platforms
        List<Platform> platforms = seedPlatforms();
        
        // Seed genres
        List<Genre> genres = seedGenres();
        
        // Seed games
        seedGames(developers, platforms, genres);
        
        System.out.println("Data seeding completed successfully");
    }
    
    private void seedRoles() {
        List<Role> roles = new ArrayList<>();
        roles.add(new Role("ROLE_USER"));
        roles.add(new Role("ROLE_ADMIN"));
        roles.add(new Role("ROLE_MOD"));
        
        roleRepository.saveAll(roles);
        System.out.println("Roles seeded");
    }
    
    private void seedUsers() {
        // Get roles
        Role userRole = roleRepository.findByName("ROLE_USER").orElseThrow();
        Role adminRole = roleRepository.findByName("ROLE_ADMIN").orElseThrow();
        Role modRole = roleRepository.findByName("ROLE_MOD").orElseThrow();
        
        // Create admin user
        User admin = new User();
        admin.setUsername("admin");
        admin.setEmail("admin@example.com");
        admin.setPassword(passwordEncoder.encode("admin123"));
        admin.setRoles(Set.of(adminRole, userRole));
        admin.setEnabled(true);
        
        // Create regular user
        User user = new User();
        user.setUsername("user");
        user.setEmail("user@example.com");
        user.setPassword(passwordEncoder.encode("user123"));
        user.setRoles(Set.of(userRole));
        user.setEnabled(true);
        
        // Create moderator
        User mod = new User();
        mod.setUsername("moderator");
        mod.setEmail("mod@example.com");
        mod.setPassword(passwordEncoder.encode("mod123"));
        mod.setRoles(Set.of(modRole, userRole));
        mod.setEnabled(true);
        
        userRepository.saveAll(List.of(admin, user, mod));
        System.out.println("Users seeded");
    }
    
    private List<Developer> seedDevelopers() {
        List<Developer> developers = new ArrayList<>();
        
        developers.add(new Developer("Nintendo", "Kyoto, Japan", "https://nintendo.com", 1889));
        developers.add(new Developer("Rockstar Games", "New York, USA", "https://rockstargames.com", 1998));
        developers.add(new Developer("CD Projekt Red", "Warsaw, Poland", "https://cdprojektred.com", 1994));
        developers.add(new Developer("Ubisoft", "Montreuil, France", "https://ubisoft.com", 1986));
        developers.add(new Developer("Electronic Arts", "Redwood City, USA", "https://ea.com", 1982));
        
        developerRepository.saveAll(developers);
        System.out.println("Developers seeded");
        
        return developers;
    }
    
    private List<Platform> seedPlatforms() {
        List<Platform> platforms = new ArrayList<>();
        
        platforms.add(new Platform("PlayStation 5", "Sony", "2020"));
        platforms.add(new Platform("Xbox Series X", "Microsoft", "2020"));
        platforms.add(new Platform("Nintendo Switch", "Nintendo", "2017"));
        platforms.add(new Platform("PC", "Various", "N/A"));
        platforms.add(new Platform("PlayStation 4", "Sony", "2013"));
        
        platformRepository.saveAll(platforms);
        System.out.println("Platforms seeded");
        
        return platforms;
    }
    
    private List<Genre> seedGenres() {
        List<Genre> genres = new ArrayList<>();
        
        genres.add(new Genre("Action", "Games focused on physical challenges"));
        genres.add(new Genre("Adventure", "Games focused on exploration and puzzle-solving"));
        genres.add(new Genre("RPG", "Games where players assume the roles of characters"));
        genres.add(new Genre("Strategy", "Games that focus on skillful thinking and planning"));
        genres.add(new Genre("Sports", "Games that simulate sports"));
        genres.add(new Genre("Simulation", "Games designed to simulate aspects of reality"));
        
        genreRepository.saveAll(genres);
        System.out.println("Genres seeded");
        
        return genres;
    }
    
    private void seedGames(List<Developer> developers, List<Platform> platforms, List<Genre> genres) {
        List<Game> games = new ArrayList<>();
        
        // The Legend of Zelda: Breath of the Wild
        Game zelda = new Game();
        zelda.setTitle("The Legend of Zelda: Breath of the Wild");
        zelda.setDescription("An open-world action-adventure game set in a post-apocalyptic Hyrule.");
        zelda.setReleaseDate(LocalDate.of(2017, 3, 3));
        zelda.setDeveloper(developers.get(0)); // Nintendo
        zelda.setPlatform(platforms.get(2)); // Nintendo Switch
        zelda.setGenres(Set.of(genres.get(0), genres.get(1))); // Action, Adventure
        zelda.setPrice(59.99);
        zelda.setImageUrl("https://imgs.search.brave.com/6P-ohHncjwZ14QELW7NUvxgilmQWRYJlRAilMYG6e5w/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9jZG4u/bW9ieWdhbWVzLmNv/bS9jb3ZlcnMvMjEz/NzY2NC10aGUtbGVn/ZW5kLW9mLXplbGRh/LWJyZWF0aC1vZi10/aGUtd2lsZC1saW1p/dGVkLWVkaXRpb24t/bmludGVuZG8tLmpw/Zw");
        zelda.setRating(9.5);
        
        // Grand Theft Auto V
        Game gtaV = new Game();
        gtaV.setTitle("Grand Theft Auto V");
        gtaV.setDescription("An action-adventure game set in the fictional state of San Andreas.");
        gtaV.setReleaseDate(LocalDate.of(2013, 9, 17));
        gtaV.setDeveloper(developers.get(1)); // Rockstar Games
        gtaV.setPlatform(platforms.get(3)); // PC
        gtaV.setGenres(Set.of(genres.get(0), genres.get(1))); // Action, Adventure
        gtaV.setPrice(29.99);
        gtaV.setImageUrl("https://upload.wikimedia.org/wikipedia/en/a/a5/Grand_Theft_Auto_V.png");
        gtaV.setRating(9.0);
        
        // The Witcher 3: Wild Hunt
        Game witcher3 = new Game();
        witcher3.setTitle("The Witcher 3: Wild Hunt");
        witcher3.setDescription("An action role-playing game set in a fantasy world based on Slavic mythology.");
        witcher3.setReleaseDate(LocalDate.of(2015, 5, 19));
        witcher3.setDeveloper(developers.get(2)); // CD Projekt Red
        witcher3.setPlatform(platforms.get(3)); // PC
        witcher3.setGenres(Set.of(genres.get(0), genres.get(2))); // Action, RPG
        witcher3.setPrice(39.99);
        witcher3.setImageUrl("https://example.com/witcher3.jpg");
        witcher3.setRating(9.7);
        
        // Assassin's Creed Valhalla
        Game acValhalla = new Game();
        acValhalla.setTitle("Assassin's Creed Valhalla");
        acValhalla.setDescription("An action role-playing game set in the Viking Age.");
        acValhalla.setReleaseDate(LocalDate.of(2020, 11, 10));
        acValhalla.setDeveloper(developers.get(3)); // Ubisoft
        acValhalla.setPlatform(platforms.get(0)); // PlayStation 5
        acValhalla.setGenres(Set.of(genres.get(0), genres.get(1), genres.get(2))); // Action, Adventure, RPG
        acValhalla.setPrice(59.99);
        acValhalla.setImageUrl("https://example.com/acvalhalla.jpg");
        acValhalla.setRating(8.5);
        
        // FIFA 22
        Game fifa22 = new Game();
        fifa22.setTitle("FIFA 22");
        fifa22.setDescription("A football simulation game.");
        fifa22.setReleaseDate(LocalDate.of(2021, 10, 1));
        fifa22.setDeveloper(developers.get(4)); // Electronic Arts
        fifa22.setPlatform(platforms.get(0)); // PlayStation 5
        fifa22.setGenres(Set.of(genres.get(4), genres.get(5))); // Sports, Simulation
        fifa22.setPrice(69.99);
        fifa22.setImageUrl("https://example.com/fifa22.jpg");
        fifa22.setRating(8.0);
        
        // Cyberpunk 2077
        Game cyberpunk = new Game();
        cyberpunk.setTitle("Cyberpunk 2077");
        cyberpunk.setDescription("An open-world action-adventure RPG set in a dystopian future.");
        cyberpunk.setReleaseDate(LocalDate.of(2020, 12, 10));
        cyberpunk.setDeveloper(developers.get(2)); // CD Projekt Red
        cyberpunk.setPlatform(platforms.get(3)); // PC
        cyberpunk.setGenres(Set.of(genres.get(0), genres.get(2))); // Action, RPG
        cyberpunk.setPrice(49.99);
        cyberpunk.setImageUrl("https://example.com/cyberpunk.jpg");
        cyberpunk.setRating(7.5);
        
        // Animal Crossing: New Horizons
        Game animalCrossing = new Game();
        animalCrossing.setTitle("Animal Crossing: New Horizons");
        animalCrossing.setDescription("A social simulation game where players develop a deserted island.");
        animalCrossing.setReleaseDate(LocalDate.of(2020, 3, 20));
        animalCrossing.setDeveloper(developers.get(0)); // Nintendo
        animalCrossing.setPlatform(platforms.get(2)); // Nintendo Switch
        animalCrossing.setGenres(Set.of(genres.get(5))); // Simulation
        animalCrossing.setPrice(59.99);
        animalCrossing.setImageUrl("https://example.com/animalcrossing.jpg");
        animalCrossing.setRating(9.0);
        
        games.addAll(List.of(zelda, gtaV, witcher3, acValhalla, fifa22, cyberpunk, animalCrossing));
        gameRepository.saveAll(games);
        System.out.println("Games seeded");
    }
}
