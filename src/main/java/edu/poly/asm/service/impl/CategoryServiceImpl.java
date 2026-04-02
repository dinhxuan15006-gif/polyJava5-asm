package edu.poly.asm.service.impl;

import edu.poly.asm.dao.CategoryDAO;
import edu.poly.asm.entity.Category;
import edu.poly.asm.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {
    @Autowired
    CategoryDAO dao;

    @Override
    public List<Category> findAll() {
        return dao.findAll();
    }
}