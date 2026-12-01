package com.ust.capstone.reposotory;

import com.ust.capstone.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByCategory(String category);

    @Query(value = "SELECT COUNT(*) FROM courses WHERE active = TRUE AND enrolled < seats", nativeQuery = true)
    Long countOpenCourses();

    @Query(value = "SELECT COALESCE(SUM(seats - enrolled), 0) FROM courses WHERE active = TRUE AND category = :category", nativeQuery = true)
    Long sumFreeSeatsByCategory(@Param("category") String category);
}
