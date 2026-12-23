package tn.iit.library.member.service;

import java.util.List;
import org.springframework.stereotype.Service;
import tn.iit.library.member.dto.MemberDTO;
import tn.iit.library.member.exception.*;
import tn.iit.library.member.model.Member;
import tn.iit.library.member.repository.MemberRepository;

@Service
public class MemberService {
    private final MemberRepository members;

    public MemberService(MemberRepository members) { this.members = members; }

    public List<MemberDTO> findAll() {
        return members.findAll().stream().map(this::toDTO).toList();
    }

    public MemberDTO findById(Long id) { return toDTO(find(id)); }

    public MemberDTO create(MemberDTO dto) {
        if (members.existsByEmail(dto.getEmail())) {
            throw new ConflictException("Email already used");
        }
        return toDTO(members.save(new Member(dto.getName(), dto.getEmail())));
    }

    public MemberDTO update(Long id, MemberDTO dto) {
        Member member = find(id);
        if (members.existsByEmailAndIdNot(dto.getEmail(), id)) {
            throw new ConflictException("Email already used");
        }
        member.setName(dto.getName());
        member.setEmail(dto.getEmail());
        return toDTO(members.save(member));
    }

    public void delete(Long id) { members.delete(find(id)); }

    private Member find(Long id) {
        return members.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member " + id + " not found"));
    }

    private MemberDTO toDTO(Member m) {
        return new MemberDTO(m.getId(), m.getName(), m.getEmail());
    }
}