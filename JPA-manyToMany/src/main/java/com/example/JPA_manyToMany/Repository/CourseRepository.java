package com.example.JPA_manyToMany.Repository;

import com.example.JPA_manyToMany.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long>
{
    List<Course> findByFeesLessThan(double fees);
}
