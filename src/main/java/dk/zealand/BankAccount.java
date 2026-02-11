package dk.zealand;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {

    private final String ownerName;

    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getBalance() {
        // TODO: studerende skal implementere (starter på 0)
        return -1;
    }

    public List<Transaction> getTransactions() {
        // TODO: studerende skal implementere (skal gemme transaktioner)
        return new ArrayList<>();
    }
}
