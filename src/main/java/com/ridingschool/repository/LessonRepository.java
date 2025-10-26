package com.ridingschool.repository;

import com.ridingschool.domain.Lesson;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LessonRepository extends JpaRepository<Lesson, Long> {

    List<Lesson> findByTitleContainingIgnoreCase(String q);

    // For Exercise 5: limit results to top 50 by title containing (case-insensitive)
    List<Lesson> findTop50ByTitleContainingIgnoreCase(String q);

    Page<Lesson> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "bookings")
    @Query("select l from Lesson l")
    Page<Lesson> findAllWithBookings(Pageable pageable);
}
