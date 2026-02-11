package dk.zealand;

public class BankService {

    public BankAccount createAccount(String ownerName) {
        // Denne del kan godt være rigtig fra start, så første test kan blive grøn hurtigt
        return new BankAccount(ownerName);
    }

    public void deposit(BankAccount account, int amount) {
        // TODO: studerende skal implementere
    }

    public boolean withdraw(BankAccount account, int amount) {
        // TODO: studerende skal implementere
        return false;
    }
}
