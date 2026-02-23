package com.complexity.analyzer.controller;

import com.complexity.analyzer.model.AnalyzeRequest;
import com.complexity.analyzer.model.AnalyzeResponse;
import com.complexity.analyzer.service.ComplexityAnalyzerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class AnalyzerController {

    @Autowired
    private ComplexityAnalyzerService analyzerService;

    @PostMapping("/analyze")
    public ResponseEntity<AnalyzeResponse> analyzeCode(@RequestBody AnalyzeRequest request) {
        try {
            String complexity = analyzerService.analyzeComplexity(request.getCode(), request.getLanguage());
            String explanation = analyzerService.getExplanation(complexity);

            AnalyzeResponse response = new AnalyzeResponse(complexity, explanation);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            AnalyzeResponse errorResponse = new AnalyzeResponse("Error", "Failed to analyze code: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Time Complexity Analyzer API is running");
    }
}
