package com.example.Crud.App.controller;

import com.example.Crud.App.model.Notes;
import com.example.Crud.App.service.NotesService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NotesController {

    private final NotesService notesService;

    public NotesController(NotesService notesService) {
        this.notesService = notesService;
    }

    @PostMapping
    public Notes createNotes(@RequestBody Notes notes) {
        return notesService.saveNotes(notes);
    }

    @GetMapping("/{id}")
    public Notes getNotes(@PathVariable Long id) {
        return notesService.getNotesById(id);
    }

    @GetMapping
    public List<Notes> getAllNotes() {
        return notesService.getAllNotes();
    }

    @PutMapping("/{id}")
    public Notes updateNotes(
            @PathVariable Long id,
            @RequestBody Notes notes
    ) {
        return notesService.updateNotes(id, notes);
    }

    @DeleteMapping("/{id}")
    public String deleteNotes(@PathVariable Long id) {
        notesService.deleteNotes(id);
        return "Notes deleted with id: " + id;
    }
}

