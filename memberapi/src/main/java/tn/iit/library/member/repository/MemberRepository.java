package tn.iit.library.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iit.library.member.model.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
}