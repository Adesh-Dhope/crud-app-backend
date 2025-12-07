package com.example.Crud.App.service;

import com.example.Crud.App.model.Teacher;
import java.util.List;

public interface TeacherService {

    Teacher saveTeacher(Teacher teacher);

    List<Teacher> getAllTeachers();

    Teacher getTeacherById(Long id);

    Teacher updateTeacher(Long id, Teacher teacher);

    void deleteTeacher(Long id);
}
