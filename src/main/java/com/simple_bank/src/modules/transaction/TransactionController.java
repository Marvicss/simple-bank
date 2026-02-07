package com.simple_bank.src.modules.transaction;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("transaction")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService){
        this.transactionService = transactionService;
    }

    @PostMapping("/")
    public ResponseEntity<Transaction> create(@RequestBody Transaction transaction){
        Transaction createdTransaction = transactionService.create(transaction);
        return ResponseEntity.ok(createdTransaction);
    }

    @GetMapping("/id")
    public ResponseEntity<Transaction> findById(@PathVariable Long id){
        Transaction transaction = transactionService.findById(id);
        return ResponseEntity.ok(transaction);
    }


}
