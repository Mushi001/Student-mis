package org.mushi001.studentmanagement.Controllers;



import io.swagger.v3.oas.annotations.Operation;

import io.swagger.v3.oas.annotations.responses.ApiResponse;

import io.swagger.v3.oas.annotations.responses.ApiResponses;

import org.mushi001.studentmanagement.DTOs.CourseDTO;

import org.mushi001.studentmanagement.Entities.Course;

import org.mushi001.studentmanagement.Services.CourseServices;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;



@RestController

@RequestMapping("/course")

public class CourseController {

    private CourseServices  courseServ;

    @Autowired

    public CourseController(CourseServices courseServ){

        this.courseServ = courseServ;

    }



    //-----------------------Create a course ---------------------------------



    @Operation(summary="Create a course")

    @ApiResponses(value = {

            @ApiResponse(responseCode = "201",description = "Course created successfully"),

            @ApiResponse(responseCode ="500",description = "Internal server error")

    })

    @PostMapping("/course")

    public ResponseEntity<?> addCourse(@RequestBody CourseDTO courseDTO){

        Course newCourse = new Course();

        newCourse.setName(courseDTO.getName());

        if(newCourse==null){

            return ResponseEntity.badRequest().build();

        }

        courseServ.addCourse(newCourse);

        return ResponseEntity.ok().build();

    }



    // --------------Find a course------------------------





    @Operation(summary = "Find a course by its name")

    @ApiResponses({

            @ApiResponse(responseCode = "200",description = "Course found"),

            @ApiResponse(responseCode = "404",description="Course not found")

    })

    @GetMapping("/course")

    public ResponseEntity<?> findCourseByName(@RequestParam String name){

        Course course = courseServ.findCourseByName(name);

        if(course==null){

            return ResponseEntity.notFound().build();

        }

        return ResponseEntity.ok().body(course);

    }



    //-------------------------Delete a course ------------------------------



    @Operation(summary = "Delete a course")

    @ApiResponses({

            @ApiResponse(responseCode = "204",description = "Delete successful"),

            @ApiResponse(responseCode = "400",description = "Deleting a course failed")

    })

    @DeleteMapping("/course")

    public void  deleteCourseByName(@RequestParam String name){

        courseServ.deleteCourseByName(name);

    }

}

