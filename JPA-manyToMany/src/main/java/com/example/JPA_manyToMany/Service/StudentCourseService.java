package com.example.JPA_manyToMany.Service;

import com.example.JPA_manyToMany.Entity.Course;
import com.example.JPA_manyToMany.Entity.Student;
import com.example.JPA_manyToMany.Repository.CourseRepository;
import com.example.JPA_manyToMany.Repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class StudentCourseService
{

    private StudentRepository studentRepository;

    private CourseRepository courseRepository;

    public Student save(Student student)
    {
        return studentRepository.save(student);
    }

    public List<Student> findAll()
    {
        return studentRepository.findAll();
    }

    public Optional<Student> findByStudentId(Long studentId)
    {
        return studentRepository.findById(studentId);
    }

    public List<Student> findStudentByNameContaining(String name)
    {
        return studentRepository.findByNameContaining(name);
    }

    public List<Course> findCourseByFeesLessThan(double fees)
    {
        return courseRepository.findByFeesLessThan(fees);
    }


    public String updateStudent(Long id, Student student)
    {
        Optional<Student> student1 = studentRepository.findById(id);

        if(student1.isPresent())
        {
            Student update = student1.get();

            update.setName(student.getName());
            update.setAge(student.getAge());
            update.setDept(student.getDept());

            if(student.getCourses()!=null)
            {
                update.setCourses(student.getCourses());
            }
            studentRepository.save(update);
            return "Updated Successfully" +id;
        }
        else
        {
            return "Not Found" + id;
        }
    }

    public String deleteStudentById(Long id) {
        Optional<Student> student = studentRepository.findById(id);

        if (student.isPresent()) {
            studentRepository.deleteById(id);
            return "Student with ID " + id + " deleted successfully!";
        } else {
            return "Student with ID " + id + " not found!";
        }
    }

    public Optional<Course> findByCourse(Long id)
    {
        return courseRepository.findById(id);
    }


}
