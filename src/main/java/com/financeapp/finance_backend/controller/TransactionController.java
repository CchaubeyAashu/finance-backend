package com.financeapp.finance_backend.controller;

import com.financeapp.finance_backend.entity.*;
import com.financeapp.finance_backend.repository.TransactionRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionRepository repo;

    // ✅ GET ALL
    @GetMapping
    public List<Transaction> getAll() {
        return repo.findAll();
    }

    // 🔒 CREATE (Token based)
    @PostMapping
    public ResponseEntity<?> create(
            @Valid @RequestBody Transaction t,
            @RequestHeader(value = "Authorization", required = false) String token) {

        if (token == null || !token.equals("Bearer ADMIN_TOKEN")) {
            return ResponseEntity.status(403).body("Invalid Token ❌");
        }

        return ResponseEntity.ok(repo.save(t));
    }

    // 🔒 UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable Long id,
            @Valid @RequestBody Transaction t,
            @RequestHeader(value = "Authorization", required = false) String token) {

        if (token == null || !token.equals("Bearer ADMIN_TOKEN")) {
            return ResponseEntity.status(403).body("Invalid Token ❌");
        }

        t.setId(id);
        return ResponseEntity.ok(repo.save(t));
    }

    // 🔒 DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable Long id,
            @RequestHeader(value = "Authorization", required = false) String token) {

        if (token == null || !token.equals("Bearer ADMIN_TOKEN")) {
            return ResponseEntity.status(403).body("Invalid Token ❌");
        }

        repo.deleteById(id);
        return ResponseEntity.ok("Deleted Successfully ✅");
    }

    // 📊 SUMMARY
    @GetMapping("/summary")
    public ResponseEntity<?> getSummary() {

        List<Transaction> list = repo.findAll();

        double totalIncome = list.stream()
                .filter(t -> "INCOME".equalsIgnoreCase(t.getType()))
                .mapToDouble(Transaction::getAmount)
                .sum();

        double totalExpense = list.stream()
                .filter(t -> "EXPENSE".equalsIgnoreCase(t.getType()))
                .mapToDouble(Transaction::getAmount)
                .sum();

        double balance = totalIncome - totalExpense;

        return ResponseEntity.ok(
                new SummaryResponse(totalIncome, totalExpense, balance)
        );
    }

    // 🔍 FILTER
    @GetMapping("/filter")
    public List<Transaction> filter(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category) {

        List<Transaction> list = repo.findAll();

        if (type != null) {
            list = list.stream()
                    .filter(t -> type.equalsIgnoreCase(t.getType()))
                    .toList();
        }

        if (category != null) {
            list = list.stream()
                    .filter(t -> category.equalsIgnoreCase(t.getCategory()))
                    .toList();
        }

        return list;
    }

    // 📄 PAGINATION
    @GetMapping("/paginated")
    public Page<Transaction> getPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return repo.findAll(PageRequest.of(page, size));
    }

    // SEARCH
    @GetMapping("/search")
    public List<Transaction> search(@RequestParam String keyword) {

        return repo.findAll().stream()
                .filter(t ->
                        (t.getCategory() != null && t.getCategory().toLowerCase().contains(keyword.toLowerCase())) ||
                                (t.getDescription() != null && t.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                )
                .toList();
    }
}