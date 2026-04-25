package live.learnwithchampak.demo.controller;

 
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public List<Student> getAllStudents() {
        return studentDao.findAll();
    }

    public Student getStudentById(Integer id) {
        return studentDao.findById(id);
    }

    public void createStudent(StudentRequest request) {
        validate(request);
        studentDao.insert(request.getName().trim(), request.getAge(), request.getCourse().trim());
    }

    public boolean updateStudent(Integer id, StudentRequest request) {
        validate(request);
        return studentDao.update(id, request.getName().trim(), request.getAge(), request.getCourse().trim()) > 0;
    }

    public boolean deleteStudent(Integer id) {
        return studentDao.delete(id) > 0;
    }

    private void validate(StudentRequest request) {
        if (request.getName() == null || request.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (request.getAge() == null || request.getAge() <= 0) {
            throw new IllegalArgumentException("Age must be greater than 0");
        }
        if (request.getCourse() == null || request.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Course is required");
        }
    }
}