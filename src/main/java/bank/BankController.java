package bank;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.*;

// the bank's URLs, as on Monday, over the Bank service
@RestController
public class BankController {
    private final Bank bank;

    public BankController(Bank bank) {
        this.bank = bank;
    }

    // GET /balance/alice: alice's balance
    @GetMapping("/balance/{name}")
    public Balance balance(@PathVariable String name) {
        Long cents = bank.balance(name);
        if (cents == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "no account named " + name);
        }
        return new Balance(name, cents);
    }

    // POST /deposit with name=alice&cents=500
    @PostMapping("/deposit")
    public Balance deposit(@RequestParam String name,
            @RequestParam long cents) {
        if (cents <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "an amount must be more than 0 cents");
        }
        if (!bank.deposit(name, cents)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "no account named " + name);
        }
        return balance(name);
    }
}
