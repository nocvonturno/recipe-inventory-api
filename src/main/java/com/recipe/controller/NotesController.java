package com.recipe.controller;

import com.recipe.controller.view.PaginatedResponse;
import com.recipe.model.Note;
import com.recipe.service.NotesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://192.168.11.135:3001")
@RequestMapping("/notes")
public class NotesController extends AbstractController {

    @Autowired
    private NotesService notesService;

    @GetMapping
    public PaginatedResponse<Note> getAllNotes(@PageableDefault(page = 0, size = 5, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        return buildPaginatedResponse(notesService.getAllNotes(pageable));
    }

    @GetMapping("/{id}")
    public Note getNoteById(@PathVariable UUID id) {
        return notesService.getNoteById(id);
    }

    @PostMapping
    public Note createNote(@RequestBody Note note) {
        return notesService.getNoteById(notesService.createNote(note).getId());
    }

    @DeleteMapping("/{id}")
    public void deleteNote(@PathVariable UUID id) {
        notesService.deleteNote(id);
    }

    @PutMapping("/{id}")
    public Note updateNote(@PathVariable UUID id, @RequestBody Note updateNote) {
        notesService.updateNote(id, updateNote);
        return notesService.getNoteById(id);
    }

}
