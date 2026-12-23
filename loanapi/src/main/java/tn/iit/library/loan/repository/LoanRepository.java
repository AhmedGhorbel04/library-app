package tn.iit.library.loan.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.library.loan.model.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    boolean existsByBookId(Long bookId);
}