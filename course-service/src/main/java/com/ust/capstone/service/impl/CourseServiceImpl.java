package com.ust.capstone.service.impl;

import com.ust.capstone.exception.CourseNotFoundException;
import com.ust.capstone.model.Course;
import com.ust.capstone.reposotory.CourseRepository;
import com.ust.capstone.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }



    @Override
    public List<Course> listCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourse(Long id) {
        return findByCourseId(id);
    }

    @Override
    public Course updateCourse(Long id, Course changes) {
        Course existing = findByCourseId(id);
        existing.setCode(changes.getCode());
        existing.setTitle(changes.getTitle());
        existing.setCategory(changes.getCategory());
        existing.setFeeCents(changes.getFeeCents());
        existing.setSeats(changes.getSeats());
        existing.setEnrolled(changes.getEnrolled());
        existing.setActive(changes.isActive());
        return courseRepository.save(existing);
    }

    @Override
    public void deleteCourse(Long id) {
        courseRepository.delete(findByCourseId(id));
    }

    /*
       calculate total revenue cost based on the active courses.
       The total cost is calculated based on the summation of feecents and the
       enrolled participants.
     */
    @Override
    public long calcRevenueCents(String category) {
        return courseRepository.findByCategory(category).stream()
                .filter(Course::isActive)
                .mapToLong(c -> c.getFeeCents() * c.getEnrolled())
                .sum();
    }

    public Course findByCourseId(Long id) {
        return courseRepository.findById(id).orElseThrow(() -> new CourseNotFoundException(id));
    }

    @Override
    public long countOpenCourses() {
        Long count = courseRepository.countOpenCourses();
        return count == null ? 0L : count;
    }

    @Override
    public long calcFreeSeats(String category) {
        Long total = courseRepository.sumFreeSeatsByCategory(category);
        return total == null ? 0L : total;
    }
}
