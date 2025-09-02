package com.university.course_management_system.service;

import com.university.course_management_system.entity.Registration;
import com.university.course_management_system.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    public Optional<Registration> getRegistrationById(Long id) {
        return registrationRepository.findById(id);
    }

    public List<Registration> getRegistrationsByStudentId(Long studentId) {
        return registrationRepository.findRegistrationsByStudentId(studentId);
    }

    public List<Registration> getRegistrationsByCourseId(Long courseId) {
        return registrationRepository.findRegistrationsByCourseId(courseId);
    }

    public Registration saveRegistration(Registration registration) {
        return registrationRepository.save(registration);
    }

    public Registration updateRegistration(Long id, Registration registrationDetails) {
        Registration existingRegistration = registrationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Registration not found with id: " + id));

        existingRegistration.setStatus(registrationDetails.getStatus());
        existingRegistration.setGrade(registrationDetails.getGrade());

        return registrationRepository.save(existingRegistration);
    }

    public void deleteRegistration(Long id) {
        registrationRepository.deleteById(id);
    }

    public boolean isStudentRegisteredForCourse(Long studentId, Long courseId) {
        return registrationRepository.findRegistrationByStudentIdAndCourseId(studentId, courseId).isPresent();
    }
}