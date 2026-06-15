package atmsimulator;

import java.util.ArrayList;
import java.util.List;

public class ATMDAO {

    private List<Account> accounts = new ArrayList<>();
    private int accountCounter = 1001;

    public void createAccount(String name, double balance) {
        Account acc = new Account(accountCounter++, name, balance);
        accounts.add(acc);
    }

    public List<Account> getAllAccounts() {
        return accounts;
    }

    public boolean deposit(int accountId, double amount) {
        for (Account acc : accounts) {
            if (acc.getAccountId() == accountId) {
                acc.deposit(amount);
                return true;
            }
        }
        return false;
    }

    public boolean withdraw(int accountId, double amount) {
        for (Account acc : accounts) {
            if (acc.getAccountId() == accountId) {
                return acc.withdraw(amount);
            }
        }
        return false;
    }
}
