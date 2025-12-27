package com.examly.springapp.controller;

import com.examly.springapp.model.Fine;
import com.examly.springapp.service.FineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fines")
public class FineController {
    @Autowired
    private FineService fineService;

    @PostMapping
    public ResponseEntity<Fine> createFine(@RequestBody Fine fine) {
        Fine saved = fineService.save(fine);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Fine>> getAllFines() {
        List<Fine> fines = fineService.findAll();
        return new ResponseEntity<>(fines, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Fine> getFineById(@PathVariable Long id) {
        Fine fine = fineService.findById(id);
        return new ResponseEntity<>(fine, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Fine> updateFine(@PathVariable Long id, @RequestBody Fine fine) {
        Fine updated = fineService.update(id, fine);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFine(@PathVariable Long id) {
        fineService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}