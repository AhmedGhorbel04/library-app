package tn.iit.library.book.dto;

import jakarta.validation.constraints.NotBlank;

public class AuthorDTO {
    private Long id;
    @NotBlank(message = "Name is required")
    private String name;

    public AuthorDTO() {}
    public AuthorDTO(Long id, String name) { this.id = id; this.name = name; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}