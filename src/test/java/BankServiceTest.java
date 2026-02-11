package dk.zealand;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * BankServiceTest
 *
 * Vigtigt:
 * - I må ikke ændre denne fil
 * - Testsene skal være røde fra start (det er meningen)
 * - Brug testsene som kravspecifikation
 *
 * Sådan arbejder du:
 * 1) Kør alle tests én gang
 * 2) Tag den første røde test
 * 3) Find Arrange, Act, Assert
 * 4) Implementér kun det minimale for at gøre den ene test grøn
 * 5) Gentag
 *
 * Tip til fejlfinding:
 * - Hvis du ser "expected: X actual: Y" så betyder det at din metode returnerer noget andet end testen forventer
 * - Kør én test ad gangen når du fejlsøger
 */
class BankServiceTest {

    private BankService bankService;

    @BeforeEach
    void setUp() {
        // Arrange: Vi laver en ny service før hver test,
        // så tests ikke påvirker hinanden.
        bankService = new BankService();
    }

    @Test
    void newAccount_shouldHaveZeroBalance() {
        // Arrange: vi opretter en konto
        BankAccount account = bankService.createAccount("Sofus");

        // Act: vi spørger kontoen om saldo
        int balance = account.getBalance();

        // Assert: en ny konto skal starte på 0
        //
        // Hvis den fejler:
        // - så mangler du sandsynligvis at initialisere balance til 0 i BankAccount
        assertEquals(0, balance);
    }

    @Test
    void deposit_shouldIncreaseBalance() {
        // Arrange
        BankAccount account = bankService.createAccount("Emil");

        // Act: vi indsætter penge
        bankService.deposit(account, 500);

        // Assert: saldo skal være steget
        //
        // Hvis den fejler:
        // - deposit gør sandsynligvis ingenting endnu
        // - eller balance bliver ikke gemt som et felt på kontoen
        assertEquals(500, account.getBalance());
    }

    @Test
    void withdraw_shouldDecreaseBalance() {
        // Arrange
        BankAccount account = bankService.createAccount("Andreas");
        bankService.deposit(account, 1000);

        // Act: vi hæver
        bankService.withdraw(account, 400);

        // Assert: 1000 - 400 = 600
        //
        // Hvis den fejler:
        // - withdraw ændrer ikke saldo endnu
        // - eller du returnerer false men trækker alligevel penge
        assertEquals(600, account.getBalance());
    }

    @Test
    void cannotWithdrawMoreThanBalance() {
        // Arrange
        BankAccount account = bankService.createAccount("Julie");

        // Act: vi prøver at hæve mere end vi har
        boolean result = bankService.withdraw(account, 200);

        // Assert:
        // - metoden skal returnere false
        // - saldo må ikke ændre sig (skal stadig være 0)
        //
        // Hvis den fejler:
        // - du mangler et if-check: hvis amount > balance, så return false
        // - eller du trækker penge alligevel
        assertFalse(result);
        assertEquals(0, account.getBalance());
    }

    @Test
    void transactionHistory_shouldBeCorrectSize() {
        // Arrange
        BankAccount account = bankService.createAccount("Mia");

        // Act: vi laver to handlinger
        bankService.deposit(account, 200);
        bankService.withdraw(account, 100);

        // Assert: der skal være 2 transaktioner i historikken
        //
        // Hvis den fejler:
        // - du har ikke oprettet en liste til transaktioner på kontoen
        // - du tilføjer ikke en Transaction ved deposit
        // - du tilføjer ikke en Transaction ved withdraw
        // - eller du tilføjer også transaktion når withdraw fejler (det må du ikke her)
        assertEquals(2, account.getTransactions().size());
    }
}
