package com.example.services;

import com.example.models.Competitor;
import com.example.models.CompetitorDTO;
import com.example.models.LoginDTO;
import com.example.repository.CompetitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST Controller for Competitor operations.
 * Provides endpoints for CRUD operations and authentication.
 */
@RestController
@RequestMapping("/api/competitors")
@CrossOrigin(origins = "*")
public class CompetitorService {

    @Autowired
    private CompetitorRepository competitorRepository;

    /**
     * Get all competitors ordered by surname.
     * @return ResponseEntity with list of all competitors
     */
    @GetMapping
    public ResponseEntity<List<Competitor>> getAll() {
        List<Competitor> competitors = competitorRepository.findAll();
        return ResponseEntity.ok(competitors);
    }

    /**
     * Get a specific competitor by ID.
     * @param id the competitor ID
     * @return ResponseEntity with the competitor if found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Competitor> getById(@PathVariable Long id) {
        Optional<Competitor> competitor = competitorRepository.findById(id);
        return competitor.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Create a new competitor.
     * @param competitorDTO the competitor data
     * @return ResponseEntity with the created competitor
     */
    @PostMapping
    public ResponseEntity<Competitor> createCompetitor(@RequestBody CompetitorDTO competitorDTO) {
        try {
            Competitor competitor = new Competitor();
            competitor.setName(competitorDTO.getName());
            competitor.setSurname(competitorDTO.getSurname());
            competitor.setAge(competitorDTO.getAge());
            competitor.setTelephone(competitorDTO.getTelephone());
            competitor.setCellphone(competitorDTO.getCellphone());
            competitor.setAddress(competitorDTO.getAddress());
            competitor.setCity(competitorDTO.getCity());
            competitor.setCountry(competitorDTO.getCountry());
            competitor.setEmail(competitorDTO.getEmail());
            competitor.setPassword(competitorDTO.getPassword());
            
            Competitor savedCompetitor = competitorRepository.save(competitor);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedCompetitor);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    /**
     * Update an existing competitor.
     * @param id the competitor ID
     * @param competitorDTO the updated competitor data
     * @return ResponseEntity with the updated competitor
     */
    @PutMapping("/{id}")
    public ResponseEntity<Competitor> updateCompetitor(@PathVariable Long id, 
                                                       @RequestBody CompetitorDTO competitorDTO) {
        Optional<Competitor> existingCompetitor = competitorRepository.findById(id);
        
        if (existingCompetitor.isPresent()) {
            Competitor competitor = existingCompetitor.get();
            competitor.setName(competitorDTO.getName());
            competitor.setSurname(competitorDTO.getSurname());
            competitor.setAge(competitorDTO.getAge());
            competitor.setTelephone(competitorDTO.getTelephone());
            competitor.setCellphone(competitorDTO.getCellphone());
            competitor.setAddress(competitorDTO.getAddress());
            competitor.setCity(competitorDTO.getCity());
            competitor.setCountry(competitorDTO.getCountry());
            
            Competitor updatedCompetitor = competitorRepository.save(competitor);
            return ResponseEntity.ok(updatedCompetitor);
        }
        
        return ResponseEntity.notFound().build();
    }

    /**
     * Delete a competitor.
     * @param id the competitor ID
     * @return ResponseEntity with no content if successful
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCompetitor(@PathVariable Long id) {
        if (competitorRepository.existsById(id)) {
            competitorRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    /**
     * Authenticate a competitor with email and password.
     * @param login the login credentials
     * @return ResponseEntity with the authenticated competitor
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO login) {
        Optional<Competitor> competitor = competitorRepository
                .findByEmailAndPassword(login.getEmail(), login.getPassword());
        
        if (competitor.isPresent()) {
            return ResponseEntity.ok(competitor.get());
        }
        
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid credentials");
    }
}

