package com.examly.springapp.controller;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {
    @Autowired
    private BookCategoryService bookCategoryService;

    @PostMapping
    public ResponseEntity<BookCategory> createCategory(@RequestBody(required = false) BookCategory bookCategory) {
        if (bookCategory == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        BookCategory saved = bookCategoryService.save(bookCategory);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BookCategory>> getAllCategories() {
        List<BookCategory> categories = bookCategoryService.findAll();
        if (categories.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getCategoryById(@PathVariable Long id) {
        BookCategory category = bookCategoryService.findById(id);
        if (category == null) {
            return new ResponseEntity<>("Book category not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(category, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> updateCategory(@PathVariable Long id, @RequestBody BookCategory bookCategory) {
        BookCategory updated = bookCategoryService.update(id, bookCategory);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        bookCategoryService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<BookCategory>> getCategoriesWithPagination(@PathVariable int page, @PathVariable int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<BookCategory> categories = bookCategoryService.findAll(pageable);
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }
}