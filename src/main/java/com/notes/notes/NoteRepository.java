package com.notes.notes;

import org.springframework.data.jpa.repository.JpaRepository;

// Spring auto-generates all SQL for you — no code needed here!
// JpaRepository<Note, Long> means: "manage Note objects with Long IDs"
public interface NoteRepository extends JpaRepository<Note, Long> {

    // ↑ "interface" means this is a contract, not an implementation.
    //   Spring generates the actual implementation at runtime — you never see it.

    // JpaRepository<Note, Long> means:
    //   Note → the entity class this repository manages
    //   Long → the data type of the primary key (@Id field)

    // By extending JpaRepository, you automatically get these methods for FREE:
    //
    //   repo.findAll()          → SELECT * FROM notes
    //   repo.save(note)         → INSERT INTO notes ... (or UPDATE if id exists)
    //   repo.findById(1L)       → SELECT * FROM notes WHERE id = 1
    //   repo.deleteById(1L)     → DELETE FROM notes WHERE id = 1
    //   repo.count()            → SELECT COUNT(*) FROM notes
    //
    // No SQL. No code. Just by extending the interface.
}