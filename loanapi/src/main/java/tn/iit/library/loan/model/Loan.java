package tn.iit.library.loan.model;

import jakarta.persistence.*;

@Entity
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long bookId;
    private String bookTitle;
    private Long memberId;
    private String memberName;

    public Loan() {}
    public Loan(Long bookId, String bookTitle, Long memberId, String memberName) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public Long getId() { return id; }
    public Long getBookId() { return bookId; }
    public String getBookTitle() { return bookTitle; }
    public Long getMemberId() { return memberId; }
    public String getMemberName() { return memberName; }
}