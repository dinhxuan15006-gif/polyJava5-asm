package edu.poly.asm.service;

import edu.poly.asm.entity.Account;

public interface AccountService {
    Account findById(String username);
}