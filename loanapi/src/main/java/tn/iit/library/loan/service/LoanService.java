package tn.iit.library.loan.service;

import java.util.List;
import feign.FeignException;
import org.springframework.stereotype.Service;
import tn.iit.library.loan.client.*;
import tn.iit.library.loan.dto.LoanDTO;
import tn.iit.library.loan.exception.*;
import tn.iit.library.loan.model.Loan;
import tn.iit.library.loan.repository.LoanRepository;

@Service
public class LoanService {
    private final LoanRepository loans;
    private final BookClient bookClient;
    private final MemberClient memberClient;

    public LoanService(LoanRepository loans, BookClient bookClient, MemberClient memberClient) {
        this.loans = loans;
        this.bookClient = bookClient;
        this.memberClient = memberClient;
    }

    public List<LoanDTO> findAll() {
        return loans.findAll().stream().map(this::toDTO).toList();
    }

    public LoanDTO findById(Long id) { return toDTO(find(id)); }

    public LoanDTO create(LoanDTO dto) {
        MemberInfo member = findMember(dto.getMemberId());
        BookInfo book = findBook(dto.getBookId());
        if (loans.existsByBookId(book.id())) {
            throw new ConflictException("Book " + book.id() + " is already on loan");
        }
        return toDTO(loans.save(new Loan(book.id(), book.title(), member.id(), member.name())));
    }

    public void delete(Long id) { loans.delete(find(id)); }

    private BookInfo findBook(Long id) {
        try {
            return bookClient.getBook(id);
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException("Book " + id + " not found");
        } catch (FeignException e) {
            throw new ServiceUnavailableException("Book service is not available");
        }
    }

    private MemberInfo findMember(Long id) {
        try {
            return memberClient.getMember(id);
        } catch (FeignException.NotFound e) {
            throw new ResourceNotFoundException("Member " + id + " not found");
        } catch (FeignException e) {
            throw new ServiceUnavailableException("Member service is not available");
        }
    }

    private Loan find(Long id) {
        return loans.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan " + id + " not found"));
    }

    private LoanDTO toDTO(Loan l) {
        return new LoanDTO(l.getId(), l.getBookId(), l.getBookTitle(),
                l.getMemberId(), l.getMemberName());
    }
}