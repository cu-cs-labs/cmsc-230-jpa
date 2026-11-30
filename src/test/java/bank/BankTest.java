package bank;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.*;
import org.springframework.boot.test.context.*;

import static org.junit.jupiter.api.Assertions.*;

// these tests start the whole program, database and all,
// and ask Spring for its Bank. They share one database, so
// a test measures what it changes, not what it finds.
@SpringBootTest
public class BankTest {
    @Autowired
    Bank bank;

    @Test
    void aDepositAdds500() {
        long before = bank.balance("alice");
        assertTrue(bank.deposit("alice", 500));
        assertEquals(before + 500, bank.balance("alice"));
    }
}
