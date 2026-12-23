package tn.iit.library.member.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.iit.library.member.dto.MemberDTO;
import tn.iit.library.member.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService service;

    public MemberController(MemberService service) { this.service = service; }

    @GetMapping
    public List<MemberDTO> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public MemberDTO one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberDTO create(@Valid @RequestBody MemberDTO dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public MemberDTO update(@PathVariable Long id, @Valid @RequestBody MemberDTO dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}