package com.example.JPA_manyToMany.Controller;

import com.example.JPA_manyToMany.Entity.Course;
import com.example.JPA_manyToMany.Entity.Student;
import com.example.JPA_manyToMany.Service.StudentCourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/map")

public class StudentCourseController
{
    @Autowired
    private StudentCourseService service;

    @PostMapping("/post")
    public Student save(@RequestBody Student student)
    {
        return service.save(student);
    }
    @GetMapping("/getAll")
    public List<Student> getAll()
    {
        return service.findAll();
    }

    @GetMapping("/getById/{id}")
    public Optional<Student> findById(@PathVariable Long id)
    {
        return service.findByStudentId(id);
    }

    @GetMapping("/{name}")
    public List<Student> findStudentsByNameContaining(@PathVariable String name)
    {
        return service.findStudentByNameContaining(name);
    }

    @GetMapping("/{price}")
    public List<Course> findCourseByFees(@PathVariable double fees)
    {
        return  service.findCourseByFeesLessThan(fees);
    }

    @PutMapping("/update/{id}")
    public String update(@PathVariable Long id, @RequestBody Student student)
    {
        return service.updateStudent(id,student);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id)
    {
        return service.deleteStudentById(id);
    }

    @GetMapping("/course/{id}")
    public Optional<Course> findByCourse(@PathVariable Long id)
    {
        return service.findByCourse(id);
    }


}











