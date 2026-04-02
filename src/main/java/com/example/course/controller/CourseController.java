package com.example.course.controller;

import com.example.course.model.Course;
import com.example.course.service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

 @Autowired
 private CourseService service;

 @PostMapping
 public ResponseEntity<?> addCourse(@RequestBody Course course){
  service.addCourse(course);
  return new ResponseEntity<>("Course added successfully", HttpStatus.CREATED);
 }

 @GetMapping
 public ResponseEntity<List<Course>> getAllCourses(){
  return new ResponseEntity<>(service.getAllCourses(), HttpStatus.OK);
 }

 @GetMapping("/{id}")
 public ResponseEntity<?> getCourse(@PathVariable int id){
  Optional<Course> course = service.getCourseById(id);

  if(course.isPresent())
   return new ResponseEntity<>(course.get(), HttpStatus.OK);

  return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);
 }

 @PutMapping("/{id}")
 public ResponseEntity<?> updateCourse(@PathVariable int id, @RequestBody Course course){

  Optional<Course> updated = service.updateCourse(id, course);

  if(updated.isPresent())
   return new ResponseEntity<>("Course updated", HttpStatus.OK);

  return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<?> deleteCourse(@PathVariable int id){

  boolean deleted = service.deleteCourse(id);

  if(deleted)
   return new ResponseEntity<>("Course deleted", HttpStatus.OK);

  return new ResponseEntity<>("Course not found", HttpStatus.NOT_FOUND);
 }

 @GetMapping("/search/{title}")
 public ResponseEntity<List<Course>> search(@PathVariable String title){
  return new ResponseEntity<>(service.searchByTitle(title), HttpStatus.OK);
 }

}
