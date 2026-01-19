package com.example.repository;

import com.example.models.Competitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Competitor entity.
 * Provides CRUD operations and custom query methods.
 */
@Repository
public interface CompetitorRepository extends JpaRepository<Competitor, Long> {
    
    /**
     * Find a competitor by email.
     * @param email the competitor's email
     * @return Optional containing the competitor if found
     */
    Optional<Competitor> findByEmail(String email);
    
    /**
     * Find a competitor by email and password for login.
     * @param email the competitor's email
     * @param password the competitor's password
     * @return Optional containing the competitor if credentials match
     */
    Optional<Competitor> findByEmailAndPassword(String email, String password);
}
