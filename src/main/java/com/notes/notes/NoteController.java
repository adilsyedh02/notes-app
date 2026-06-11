package com.notes.notes;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController              
// This class handles HTTP requests -- @controller this handles web requests, 
// @responseBody - automatically converts/serializes the return value to JS
@RequestMapping("/api/notes")
// All endpoints start with /api/notes
// getAllNotes() handles GET requests to /api/notes
// createNote() handles POST requests to /api/notes
@CrossOrigin("*")            
// Allows the browser to call this API
public class NoteController {

    private final NoteRepository repo;

    public NoteController(NoteRepository repo) {
        this.repo = repo;
        // Inject the repository into the controller
        // This is called as Dependency Injection (DI)
    }

    // GET /api/notes  →  returns all notes as JSON
    @GetMapping
    public List<Note> getAllNotes() {
        return repo.findAll();
    }

    // POST /api/notes  →  saves a new note, returns it as JSON
    @PostMapping
    public Note createNote(@RequestBody Note note) {
        return repo.save(note);
    }
}