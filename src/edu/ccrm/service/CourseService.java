

package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Instructor;
import edu.ccrm.domain.Semester;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class CourseService {
    private static CourseService instance;

    private final Map<String, Course> courseMap; 

    private CourseService() {
        this.courseMap = new ConcurrentHashMap<>();
    }

    public static CourseService getInstance() {
        if (instance == null) {
            instance = new CourseService();
        }
        return instance;
    }


    public void addCourse(Course course) {
        courseMap.put(course.getCode(), course); 
    }
    
    public List<Course> getAllCourses() {
        return new ArrayList<>(courseMap.values());
    }

    public Optional<Course> findByCode(String code) {
        return Optional.ofNullable(courseMap.get(code));
    }
    
    public List<Course> searchByInstructor(Instructor instructor) {
        return courseMap.values().stream()
            .filter(c -> c.getInstructor() != null && c.getInstructor().equals(instructor))
            .collect(Collectors.toList());
    }
    

    public boolean updateCourse(String courseCode, String newTitle, int newCredits, Instructor newInstructor, Semester newSemester, String newDepartment) {
        return findByCode(courseCode).map(course -> {
        
            Course newCourse = new Course.Builder(courseCode)
                .title(newTitle)
                .credits(newCredits)
                .instructor(newInstructor)
                .semester(newSemester)
                .department(newDepartment)
                .build();
            
            this.courseMap.put(courseCode, newCourse);
            return true;
        }).orElse(false);
    }
    public boolean deactivateCourse(String courseCode) {
        return findByCode(courseCode).map(course -> {
        
            Course updatedCourse = new Course.Builder(courseCode)
                .title(course.getTitle() + " (DEACTIVATED)")
                .credits(course.getCredits())
                .instructor(course.getInstructor())
                .semester(course.getSemester())
                .department(course.getDepartment())
                .build();

            this.courseMap.put(courseCode, updatedCourse);
            return true;
        }).orElse(false);
    }

    public List<Course> searchAndFilterCourses(Predicate<Course> filter) {
        if (filter == null) {
            filter = course -> true;
        }
        
        return courseMap.values().stream()
                .filter(filter)
                .collect(Collectors.toList());
    }
}