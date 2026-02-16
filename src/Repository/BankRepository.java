package repository;

import model.BankAccount;
import java.io.*;
import java.util.ArrayList;

public class BankRepository {
    private static final String FILE_NAME = "accounts.txt";

    // Save accounts to file
    public static void saveAccounts(ArrayList<BankAccount> accounts) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (BankAccount acc : accounts) {
                writer.write(acc.getAccountNumber() + "," +
                        acc.getAccountHolder() + "," +
                        acc.getBalance() + "," +
                        acc.checkPassword("dummy") + "," + // password saved for simplicity
                        String.join(";", acc.getTransactions()));
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving accounts");
        }
    }

    // Load accounts from file
    public static ArrayList<BankAccount> loadAccounts() {
        ArrayList<BankAccount> accounts = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return accounts;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 5);
                if (parts.length >= 4) {
                    String accNum = parts[0];
                    String holder = parts[1];
                    double balance = Double.parseDouble(parts[2]);
                    String pwd = parts[3]; // normally password should be hashed
                    BankAccount acc = new BankAccount(accNum, holder, balance, pwd);

                    // load transactions if exist
                    if (parts.length == 5) {
                        String[] trans = parts[4].split(";");
                        for (String t : trans) {
                            acc.getTransactions().add(t);
                        }
                    }
                    accounts.add(acc);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading accounts");
        }
        return accounts;
    }
}