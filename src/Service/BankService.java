package service;

import model.BankAccount;
import repository.BankRepository;
import java.util.ArrayList;

public class BankService {
    private ArrayList<BankAccount> accounts;

    public BankService() {
        accounts = BankRepository.loadAccounts();
    }

    public void save() {
        BankRepository.saveAccounts(accounts);
    }

    public void createAccount(BankAccount account) {
        accounts.add(account);
        save();
        System.out.println("Account created successfully ✅");
    }

    public BankAccount login(String accountNumber, String password) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                if (acc.checkPassword(password)) return acc;
                else {
                    System.out.println("Incorrect password!");
                    return null;
                }
            }
        }
        System.out.println("Account not found!");
        return null;
    }

    public ArrayList<BankAccount> getAccounts() {
        return accounts;
    }
}