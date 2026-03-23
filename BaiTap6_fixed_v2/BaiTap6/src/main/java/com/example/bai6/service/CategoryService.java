package com.example.bai6.service;

import com.example.bai6.model.Category;
import com.example.bai6.store.InMemoryStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final InMemoryStore store;

    public CategoryService(InMemoryStore store) {
        this.store = store;
    }

    public List<Category> getAllCategories() {
        return store.getAllCategories();
    }

    public Category getCategoryById(Integer id) {
        return store.getCategoryById(id);
    }
}
