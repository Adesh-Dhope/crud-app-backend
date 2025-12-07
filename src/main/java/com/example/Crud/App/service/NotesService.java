package com.example.Crud.App.service;

import com.example.Crud.App.model.Notes;
import java.util.List;

public interface NotesService {

    Notes saveNotes(Notes notes);

    Notes getNotesById(Long id);

    List<Notes> getAllNotes();

    Notes updateNotes(Long id, Notes notes);

    void deleteNotes(Long id);
}

