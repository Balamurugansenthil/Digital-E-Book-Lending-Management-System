package com.examly.springapp.service;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.repository.BorrowRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BorrowServiceImpl implements BorrowService {
    @Autowired
    private BorrowRepo borrowRepo;

    @Override
    public Borrow save(Borrow borrow) {
        return borrowRepo.save(borrow);
    }

    @Override
    public List<Borrow> findAll() {
        return borrowRepo.findAll();
    }

    @Override
    public Borrow findById(Long id) {
        return borrowRepo.findById(id).orElse(null);
    }

    @Override
    public Borrow update(Long id, Borrow borrow) {
        borrow.setBorrowId(id);
        return borrowRepo.save(borrow);
    }

    @Override
    public void deleteById(Long id) {
        borrowRepo.deleteById(id);
    }
}