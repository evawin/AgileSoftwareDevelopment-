package ie.atu.dip;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class BankingAppTest {
    private BankingApp app;

    @BeforeAll
    static void initAll() {
        System.out.println(" BankingApp test suite is starting...");
    }

    @BeforeEach
    void init() {
        app = new BankingApp();
        app.addAccount("Alice", 1000.0);
        app.addAccount("Bob", 500.0);
    }

    @Test
    void testDepositSuccess() {
        assertTrue(app.deposit("Alice", 200));
        assertEquals(1200.0, app.getBalance("Alice"));
    }

    @Test
    void testWithdrawSuccess() {
        assertTrue(app.withdraw("Bob", 100));
        assertEquals(400.0, app.getBalance("Bob"));
    }

    @Test
    void testWithdrawFailDueToInsufficientFunds() {
        assertFalse(app.withdraw("Bob", 1000));
    }

    @Test
    void testApproveLoanValid() {
        assertTrue(app.approveLoan("Alice", 300));
        assertEquals(300.0, app.getLoan("Alice"));
    }

    @Test
    void testRepayLoanValid() {
        app.approveLoan("Alice", 300);
        assertTrue(app.repayLoan("Alice", 200));
        assertEquals(100.0, app.getLoan("Alice"));
    }

    @Test
    void testRepayLoanTooMuch() {
        app.approveLoan("Alice", 300);
        assertFalse(app.repayLoan("Alice", 400));
    }

    @Test
    void testDepositToNonExistentAccount() {
        assertFalse(app.deposit("Charlie", 100));
    }

    @ParameterizedTest
    @ValueSource(doubles = {-100, 0})
    void testInvalidDepositAmount(double amount) {
        assertThrows(IllegalArgumentException.class, () -> {
            Account acc = new Account("TestUser", 100);
            acc.deposit(amount);
        });
    }

    @Test
    void testInitialDepositCannotBeNegative() {
        assertThrows(IllegalArgumentException.class, () -> {
            app.addAccount("Negative", -100);
        });
    }

    @Test
    void testGetBalanceOfUnknownAccountReturnsNull() {
        assertNull(app.getBalance("Ghost"));
    }

    @Test
    @Timeout(1)
    void testPerformanceOfGetTotalDeposits() {
        assertDoesNotThrow(() -> app.getTotalDeposits());
    }

    @AfterEach
    void tearDown() {
        System.out.println("Test is finished");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("All of the BankingApp tests are complete.");
    }
}
