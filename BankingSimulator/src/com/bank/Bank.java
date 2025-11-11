package com.bank;

import java.util.HashMap;
import java.util.Random;
import com.bank.exceptions.*;

public class Bank {
    private HashMap<String, Account> accounts = new HashMap<>();
    private Random random = new Random();

    public Account createAccount(String name) throws InvalidNameException {
        if (name == null || name.trim().isEmpty()) throw new InvalidNameException("Name cannot be empty!");
        String initials = name.trim().substring(0,1).toUpperCase();
        String accountNumber = initials + (1000 + random.nextInt(9000));
        Account newAccount = new Account(accountNumber, name.trim());
        accounts.put(accountNumber, newAccount);
        return newAccount;
    }

    public Account getAccount(String accountNumber) throws AccountNotFoundException {
        Account acc = accounts.get(accountNumber);
        if (acc == null) throw new AccountNotFoundException("Account not found: " + accountNumber);
        return acc;
    }

    public void deposit(String accountNumber, double amount)
            throws AccountNotFoundException, InvalidAmountException {
        Account acc = getAccount(accountNumber);
        acc.deposit(amount);
    }

    public void withdraw(String accountNumber, double amount)
            throws AccountNotFoundException, InvalidAmountException, InsufficientBalanceException {
        Account acc = getAccount(accountNumber);
        acc.withdraw(amount);
    }

    public void transfer(String fromAccNo, String toAccNo, double amount)
            throws AccountNotFoundException, InvalidAmountException, InsufficientBalanceException {
        Account from = getAccount(fromAccNo);
        Account to = getAccount(toAccNo);
        if (amount <= 0) throw new InvalidAmountException("Transfer amount must be greater than zero!");
        
        from.withdraw(amount);
        to.deposit(amount);
    }

    public void showBalance(String accountNumber) throws AccountNotFoundException {
        System.out.println(getAccount(accountNumber).toString());
    }
}
