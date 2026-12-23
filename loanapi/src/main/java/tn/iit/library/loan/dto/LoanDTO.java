package tn.iit.library.loan.dto;

import jakarta.validation.constraints.NotNull;

public class LoanDTO {
    private Long id;
    @NotNull(message = "Book id is required")
    private Long bookId;
    private String bookTitle;
    @NotNull(message = "Member id is required")
    private Long memberId;
    private String memberName;

    public LoanDTO() {}
    public LoanDTO(Long id, Long bookId, String bookTitle, Long memberId, String memberName) {
        this.id = id;
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
    public Long getMemberId() { return memberId; }
    public void setMemberId(Long memberId) { this.memberId = memberId; }
    public String getMemberName() { return memberName; }
    public void setMemberName(String memberName) { this.memberName = memberName; }
}