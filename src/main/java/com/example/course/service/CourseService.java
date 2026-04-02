package com.example.course.service;

import com.example.course.model.Course;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CourseService {

 private List<Course> courses = new ArrayList<>();

 public List<Course> getAllCourses(){
  return courses;
 }

 public Course addCourse(Course course){
  courses.add(course);
  return course;
 }

 public Optional<Course> getCourseById(int id){
  return courses.stream().filter(c -> c.getCourseId()==id).findFirst();
 }

 public boolean deleteCourse(int id){
  return courses.removeIf(c -> c.getCourseId()==id);
 }

 public Optional<Course> updateCourse(int id, Course newCourse){
  Optional<Course> existing = getCourseById(id);
  existing.ifPresent(c -> {
   c.setTitle(newCourse.getTitle());
   c.setDuration(newCourse.getDuration());
   c.setFee(newCourse.getFee());
  });
  return existing;
 }

 public List<Course> searchByTitle(String title){
  List<Course> result = new ArrayList<>();
  for(Course c : courses){
   if(c.getTitle().toLowerCase().contains(title.toLowerCase())){
    result.add(c);
   }
  }
  return result;
 }
}
