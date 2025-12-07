package com.example.Crud.App.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Crud.App.model.Notes;

public interface NotesRepository extends JpaRepository<Notes, Long> {
}
