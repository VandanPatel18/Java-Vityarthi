package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Student;
import edu.ccrm.util.DuplicateEnrollmentException;
import edu.ccrm.util.MaxCreditLimitExceededException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Map; 
import java.util.concurrent.ConcurrentHashMap; 

public class EnrollmentService {
    private static EnrollmentService instance;
    private final Map<String, Enrollment> enrollmentMap;
    private static final int MAX_CREDITS_PER_SEMESTER = 21;
    private final StudentService studentService = StudentService.getInstance(); 

    private EnrollmentService() {
        this.enrollmentMap = new ConcurrentHashMap<>();
    }

    public static EnrollmentService getInstance() {
        if (instance == null) {
            instance = new EnrollmentService();
        }
        return instance;
    }

    public List<Enrollment> getAllEnrollments() {
        return new ArrayList<>(enrollmentMap.values());
    }

    public void enrollStudent(Student student, Course course) throws MaxCreditLimitExceededException {
        String enrollmentKey = student.getRegNo() + "-" + course.getCode();
        
        if (enrollmentMap.containsKey(enrollmentKey)) {
             throw new DuplicateEnrollmentException("Student " + student.getRegNo() + " is already enrolled in course " + course.getCode());
        }
        int currentCredits = student.getEnrolledCourses().stream()
            .mapToInt(e -> e.getCourse().getCredits())
            .sum();
        
        if (currentCredits + course.getCredits() > MAX_CREDITS_PER_SEMESTER) {
            throw new MaxCreditLimitExceededException("Cannot enroll. Max credit limit of " + MAX_CREDITS_PER_SEMESTER + " exceeded.");
        }

        Enrollment enrollment = new Enrollment(student, course);
        enrollmentMap.put(enrollmentKey, enrollment);
        student.addEnrollment(enrollment); 
    }
    public void recordMarks(String studentRegNo, String courseCode, double marks) {
        String enrollmentKey = studentRegNo + "-" + courseCode;
        
        Enrollment enrollment = enrollmentMap.get(enrollmentKey);

        if (enrollment != null) {
            enrollment.setMarks(marks);
            System.out.println("Marks recorded successfully for " + studentRegNo + " in " + courseCode);
        } else {
            System.err.println("Error: Student " + studentRegNo + " is not enrolled in course " + courseCode);
        }
    }
    
    public boolean unenrollStudent(String studentRegNo, String courseCode) {
        Student student = studentService.findByRegNo(studentRegNo).orElse(null);
        
        if (student == null) {
            System.out.println("Error: Student with RegNo " + studentRegNo + " not found.");
            return false;
        }

        String enrollmentKey = studentRegNo + "-" + courseCode;
        Enrollment removedEnrollment = enrollmentMap.remove(enrollmentKey);

        if (removedEnrollment != null) {
            student.unenrollCourse(courseCode); 
            
            System.out.println("Student " + studentRegNo + " successfully unenrolled from " + courseCode + ".");
            return true;
        }

        System.out.println("Error: Student " + studentRegNo + " was not enrolled in " + courseCode + ".");
        return false;
    }
}