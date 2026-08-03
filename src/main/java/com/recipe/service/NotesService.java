package com.recipe.service;

import com.recipe.model.Note;
import com.recipe.repository.NotesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.ZonedDateTime;
import java.util.UUID;

@Service
public class NotesService {
    @Autowired
    private NotesRepository notesRepository;

    public Page<Note> getAllNotes(Pageable pageable) {
        return notesRepository.findAll(pageable);
    }

    public Note getNoteById(UUID id) {
        return notesRepository.findById(id).orElse(null);
    }

    public Note createNote(Note note) {
        ZonedDateTime now = ZonedDateTime.now();
        note.setCreatedAt(now);
        return notesRepository.save(note);
    }

    public Note updateNote(UUID id, Note updateNote) {
        Note note = notesRepository.findById(id).orElse(null);
        if (note != null) {
            ZonedDateTime now = ZonedDateTime.now();
            note.setTitle(updateNote.getTitle());
            note.setContent(updateNote.getContent());
            note.setUpdatedAt(now);
            return notesRepository.save(note);
        }
        return null;
    }

    public void deleteNote(UUID id) {
        notesRepository.deleteById(id);
    }
}
