package edu.poly.asm.service.impl;

import edu.poly.asm.dao.AccountDAO;
import edu.poly.asm.entity.Account;
import edu.poly.asm.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl implements AccountService {
    @Autowired
    AccountDAO dao;

    @Override
    public Account findById(String username) {
        return dao.findById(username).orElse(null);
    }
}