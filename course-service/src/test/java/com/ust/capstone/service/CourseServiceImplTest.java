package com.ust.capstone.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import com.ust.capstone.reposotory.CourseRepository;
import com.ust.capstone.service.impl.CourseServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.ust.capstone.exception.CourseNotFoundException;
import com.ust.capstone.model.Course;

@ExtendWith(MockitoExtension.class)
class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseServiceImpl courseService;

    @Test
    void shouldAddRevenueOfActiveCoursesOnly() {
        Course active = course("CN-106", 19500, 3, true);     // 19500 x 3 = 58500
        Course inactive = course("CN-102", 17000, 19, false); // not offered, so not counted
        when(courseRepository.findByCategory("Cooking")).thenReturn(List.of(active, inactive));

        long revenue = courseService.calcRevenueCents("Cooking");

        assertEquals(58500L, revenue);
        verify(courseRepository).findByCategory("Cooking");
    }

    @Test
    void shouldThrowCourseNotFoundWhenIdIsUnknown() {
        when(courseRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(CourseNotFoundException.class, () -> courseService.getCourse(99L));
        verify(courseRepository).findById(99L);
    }

    private static Course course(String code, long feeCents, int enrolled, boolean active) {
        Course course = new Course();
        course.setCode(code);
        course.setTitle("Test course");
        course.setCategory("Cooking");
        course.setFeeCents(feeCents);
        course.setSeats(30);
        course.setEnrolled(enrolled);
        course.setActive(active);
        return course;
    }
}
