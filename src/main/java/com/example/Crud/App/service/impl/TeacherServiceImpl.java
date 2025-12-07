package com.example.Crud.App.service.impl;

import com.example.Crud.App.model.Teacher;
import com.example.Crud.App.repository.TeacherRepository;
import com.example.Crud.App.service.TeacherService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;

    public TeacherServiceImpl(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    @Override
    public Teacher saveTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    @Override
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found!"));
    }

    @Override
    public Teacher updateTeacher(Long id, Teacher updatedTeacher) {
        Teacher existing = getTeacherById(id);
        existing.setTeacherName(updatedTeacher.getTeacherName());
        existing.setTeacherSalary(updatedTeacher.getTeacherSalary());
        existing.setTeacherGender(updatedTeacher.getTeacherGender());
        existing.setTeacherSubject(updatedTeacher.getTeacherSubject());
        existing.setTeacherClass(updatedTeacher.getTeacherClass());
        return teacherRepository.save(existing);
    }

    @Override
    public void deleteTeacher(Long id) {
        teacherRepository.deleteById(id);
    }
}
