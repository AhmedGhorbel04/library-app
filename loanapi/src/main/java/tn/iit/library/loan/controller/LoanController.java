package tn.iit.library.loan.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import tn.iit.library.loan.dto.LoanDTO;
import tn.iit.library.loan.service.LoanService;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    private final LoanService service;

    public LoanController(LoanService service) { this.service = service; }

    @GetMapping
    public List<LoanDTO> all() { return service.findAll(); }

    @GetMapping("/{id}")
    public LoanDTO one(@PathVariable Long id) { return service.findById(id); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LoanDTO create(@Valid @RequestBody LoanDTO dto) { return service.create(dto); }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { service.delete(id); }
}