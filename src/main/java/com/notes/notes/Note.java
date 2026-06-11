package com.notes.notes;

import jakarta.persistence.*;

@Entity                    // Tells JPA: "this class = a database table"
@Table(name = "notes")
public class Note {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment ID
    private Long id;

    private String content;

    // Getters and setters
    public Long getId()            { return id; }
    public String getContent()     { return content; }
    public void setContent(String content) { this.content = content; }
}