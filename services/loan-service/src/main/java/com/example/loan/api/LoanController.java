
package com.example.loan.api;

import com.example.loan.domain.Loan;
import com.example.loan.domain.LoanRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.net.URI;
import java.util.Map;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanRepository repo;
    private final RestClient client;

    public LoanController(LoanRepository repo) {
        this.repo = repo;
        String scoringUrl = System.getenv().getOrDefault("SCORING_URL", "http://localhost:8082");
        this.client = RestClient.builder().baseUrl(scoringUrl).build();
    }

    @PostMapping
    public ResponseEntity<Loan> create(@Valid @RequestBody LoanDTO dto) {
        // call scoring-service
        var score = client.get()
                .uri(uriBuilder -> uriBuilder.path("/api/score").queryParam("email", "borrower"+dto.borrowerId()+"@example.com").build())
                .retrieve().body(Map.class);
        int creditScore = (Integer) score.get("score");
        String grade = (String) score.get("grade");

        Loan loan = Loan.builder()
                .borrowerId(dto.borrowerId())
                .principal(dto.principal())
                .creditScore(creditScore)
                .creditGrade(grade)
                .build();
        Loan saved = repo.save(loan);
        return ResponseEntity.created(URI.create("/api/loans/" + saved.getId())).body(saved);
    }

    @GetMapping
    public java.util.List<Loan> list() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Loan> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
