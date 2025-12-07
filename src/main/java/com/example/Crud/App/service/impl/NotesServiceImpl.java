package com.example.Crud.App.service.impl;

import com.example.Crud.App.model.Notes;
import com.example.Crud.App.repository.NotesRepository;
import com.example.Crud.App.service.NotesService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotesServiceImpl implements NotesService {

    private final NotesRepository notesRepository;

    public NotesServiceImpl(NotesRepository notesRepository) {
        this.notesRepository = notesRepository;
    }

    @Override
    public Notes saveNotes(Notes notes) {
        return notesRepository.save(notes);
    }

    @Override
    public Notes getNotesById(Long id) {
        return notesRepository.findById(id).orElse(null);
    }

    @Override
    public List<Notes> getAllNotes() {
        return notesRepository.findAll();
    }

    @Override
    public Notes updateNotes(Long id, Notes notes) {
        Notes existing = notesRepository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setTopic(notes.getTopic());
        existing.setExplanation(notes.getExplanation());

        return notesRepository.save(existing);
    }

    @Override
    public void deleteNotes(Long id) {
        notesRepository.deleteById(id);
    }
}

