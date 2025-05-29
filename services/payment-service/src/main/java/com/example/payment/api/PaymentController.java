
package com.example.payment.api;

import com.example.payment.domain.Payment;
import com.example.payment.domain.PaymentRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.net.URI;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentRepository repo;
    private final RestClient loanClient;

    public PaymentController(PaymentRepository repo) {
        this.repo = repo;
        String loanUrl = System.getenv().getOrDefault("LOAN_URL", "http://localhost:8083");
        this.loanClient = RestClient.builder().baseUrl(loanUrl).build();
    }

    @PostMapping
    public ResponseEntity<Payment> create(@Valid @RequestBody PaymentDTO dto) {
        // Verify loan exists
        var exists = loanClient.get().uri("/api/loans/{id}", dto.loanId())
                .retrieve()
                .toBodilessEntity()
                .getStatusCode().is2xxSuccessful();
        if (!exists) return ResponseEntity.badRequest().build();

        Payment p = Payment.builder().loanId(dto.loanId()).amount(dto.amount()).build();
        Payment saved = repo.save(p);
        return ResponseEntity.created(URI.create("/api/payments/" + saved.getId())).body(saved);
    }

    @GetMapping
    public java.util.List<Payment> list() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> get(@PathVariable Long id) {
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
