package edu.poly.asm.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.poly.asm.entity.Category;

public interface CategoryDAO extends JpaRepository<Category, Integer> {
}
