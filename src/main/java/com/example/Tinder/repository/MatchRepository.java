package com.example.Tinder.repository;

import com.example.Tinder.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
    boolean existsByUserId1AndUserId2(Long userId1, Long userId2);
}
