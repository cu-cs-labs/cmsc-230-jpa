package bank;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;

// the bank's rules, over the repository; Spring makes one
// and hands it the repository
@Service
public class Bank {
    private final AccountRepository accounts;

    public Bank(AccountRepository accounts) {
        this.accounts = accounts;
        accounts.save(new Account("alice", 1250));
        accounts.save(new Account("bob", 250));
    }

    // the balance, or null when there is no such account
    public Long balance(String name) {
        return accounts.findById(name)
                .map(Account::getCents).orElse(null);
    }

    // adds cents to name's balance, in one transaction;
    // false when there is no such account
    @Transactional
    public boolean deposit(String name, long cents) {
        Account account =
                accounts.findById(name).orElse(null);
        if (account == null) {
            return false;
        }
        account.setCents(account.getCents() + cents);
        return true;
    }
}
