
package com.example.borrower.api;

import com.example.borrower.domain.Borrower;
import com.example.borrower.domain.BorrowerRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/borrowers")
public class BorrowerController {

    private final BorrowerRepository repo;

    public BorrowerController(BorrowerRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Borrower> create(@Valid @RequestBody BorrowerDTO dto) {
        Borrower b = Borrower.builder()
                .name(dto.name())
                .email(dto.email())
                .ssnMasked(dto.ssnMasked())
                .build();
        Borrower saved = repo.save(b);
        return ResponseEntity.created(URI.create("/api/borrowers/" + saved.getId())).body(saved);
    }

    @GetMapping
    public List<Borrower> list() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Borrower> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
