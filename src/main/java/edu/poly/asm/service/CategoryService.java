package edu.poly.asm.service;

import java.util.List;

import edu.poly.asm.entity.Category;

public interface CategoryService {
    List<Category> findAll();
}