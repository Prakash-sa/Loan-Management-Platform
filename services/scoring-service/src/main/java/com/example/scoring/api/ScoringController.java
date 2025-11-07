
package com.example.scoring.api;

import jakarta.validation.constraints.Email;
import org.springframework.web.bind.annotation.*;

import java.util.Random;

@RestController
@RequestMapping("/api/score")
public class ScoringController {
    private final Random random = new Random();

    @GetMapping
    public ScoreResponse score(@RequestParam @Email String email) {
        int base = 600 + random.nextInt(201); // 600-800
        String grade = base >= 750 ? "A" : base >= 700 ? "B" : "C";
        return new ScoreResponse(base, grade);
    }
}
