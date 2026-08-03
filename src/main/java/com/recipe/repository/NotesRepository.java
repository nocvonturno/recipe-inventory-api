package com.recipe.repository;

import com.recipe.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface NotesRepository extends JpaRepository<Note, UUID> {
}
