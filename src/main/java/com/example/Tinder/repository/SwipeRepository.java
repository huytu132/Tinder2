package com.example.Tinder.repository;

import com.example.Tinder.entity.Swipe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SwipeRepository extends JpaRepository<Swipe, Long> {
    boolean existsByFromUserIdAndToUserIdAndLiked(Long fromUserId, Long toUserId, boolean liked);
    boolean existsByToUserIdAndFromUserIdAndLiked(Long toUserId, Long fromUserId, boolean liked);
}
