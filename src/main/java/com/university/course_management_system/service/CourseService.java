package com.university.course_management_system.service;

import com.university.course_management_system.entity.Course;
import com.university.course_management_system.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Optional<Course> getCourseByCode(String code) {
        return courseRepository.findByCode(code);
    }

    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, Course courseDetails) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

        existingCourse.setCode(courseDetails.getCode());
        existingCourse.setTitle(courseDetails.getTitle());
        existingCourse.setDescription(courseDetails.getDescription());
        existingCourse.setCreditHours(courseDetails.getCreditHours());
        existingCourse.setMaxStudents(courseDetails.getMaxStudents());

        return courseRepository.save(existingCourse);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    public List<Course> searchCourses(String title) {
        return courseRepository.findCoursesByTitleContainingIgnoreCase(title);
    }

    public List<Course> getAvailableCourses() {
        return courseRepository.findCoursesWithAvailableSlots();
    }

    public boolean isCourseFull(Long courseId) {
        Course targetCourse = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Long currentActiveRegistrations = courseRepository.countActiveRegistrationsForCourse(courseId);
        return currentActiveRegistrations >= targetCourse.getMaxStudents();
    }
}