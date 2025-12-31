package com.example.teachercrud;



import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherRepository repo;

    public TeacherController(TeacherRepository repo) {
        this.repo = repo;
    }

    // READ ALL TEACHERS
    @GetMapping
    public List<Teacher> getAllTeachers() {
        return repo.findAll();
    }

    // CREATE TEACHER
    @PostMapping
    public String addTeacher(@RequestBody Teacher teacher) {
        repo.save(teacher);
        return "Teacher added successfully";
    }

    // DELETE TEACHER
    @DeleteMapping("/{id}")
    public String deleteTeacher(@PathVariable int id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Teacher deleted successfully";
        }
        return "Teacher not found";
    }

    // UPDATE TEACHER
    @PutMapping("/{id}")
    public String updateTeacher(@PathVariable int id,
                                @RequestBody Teacher updatedTeacher) {

        return repo.findById(id)
                .map(teacher -> {
                    teacher.setTeacherName(updatedTeacher.getTeacherName());
                    teacher.setSubject(updatedTeacher.getSubject());
                    repo.save(teacher);
                    return "Teacher updated successfully";
                })
                .orElse("Teacher not updated");
    }
}

