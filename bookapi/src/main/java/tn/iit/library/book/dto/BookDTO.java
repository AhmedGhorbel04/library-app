package tn.iit.library.book.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookDTO {
    private Long id;
    @NotBlank(message = "Title is required")
    private String title;
    @NotNull(message = "Year is required")
    private Integer year;
    @NotNull(message = "Author id is required")
    private Long authorId;
    private String authorName;

    public BookDTO() {}
    public BookDTO(Long id, String title, Integer year, Long authorId, String authorName) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.authorId = authorId;
        this.authorName = authorName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
}