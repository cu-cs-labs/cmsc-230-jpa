package bank;

import jakarta.persistence.*;

// one row of the table account: Hibernate makes the table
// from this class, and a row into an object and back
@Entity
public class Account {
    @Id
    private String name;
    private long cents;

    protected Account() {
    }

    public Account(String name, long cents) {
        this.name = name;
        this.cents = cents;
    }

    public String getName() {
        return name;
    }

    public long getCents() {
        return cents;
    }

    public void setCents(long cents) {
        this.cents = cents;
    }
}
