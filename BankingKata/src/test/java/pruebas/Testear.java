package pruebas;

import bankingKata.Accountque;
import bankingKata.BalanceLimitException;
import bankingKata.NegativeValueException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class Testear {

    @ParameterizedTest()
    @CsvSource({"100, 100", "500, 500", "1, 1"})
    void depositUpdatesBalance(int amount, int expectedBalance) throws NegativeValueException {
        Accountque account = new Accountque();
        account.deposit(amount);
        String lastLine = lastTransactionLine(account.printStatement());
        Assertions.assertTrue(lastLine.contains(String.valueOf(expectedBalance)));
    }

    @ParameterizedTest()
    @CsvSource({"200", "50", "1000"})
    void depositRecordsPositiveAmount(int amount) throws NegativeValueException {
        Accountque account = new Accountque();
        account.deposit(amount);
        String lastLine = lastTransactionLine(account.printStatement());
        Assertions.assertTrue(lastLine.contains(String.valueOf(amount)));
        Assertions.assertFalse(lastLine.contains("-" + amount));
    }

    @ParameterizedTest()
    @CsvSource({"0", "-1", "-100"})
    void depositNonPositiveAmountThrowsException(int amount) {
        Accountque account = new Accountque();
        Assertions.assertThrows(NegativeValueException.class, () -> account.deposit(amount));
    }

    @ParameterizedTest()
    @CsvSource({"0", "-5", "-999"})
    void depositExceptionCarriesValue(int amount) {
        Accountque account = new Accountque();
        NegativeValueException ex = Assertions.assertThrows(NegativeValueException.class, () -> account.deposit(amount));
        Assertions.assertEquals(amount, ex.getValue());
    }

    @ParameterizedTest()
    @CsvSource({"0", "-1", "-50"})
    void balanceUnchangedAfterRejectedDeposit(int badAmount) throws NegativeValueException {
        Accountque account = new Accountque();
        account.deposit(100);
        Assertions.assertThrows(NegativeValueException.class, () -> account.deposit(badAmount));
        String lastLine = lastTransactionLine(account.printStatement());
        Assertions.assertTrue(lastLine.contains("100"));
    }

    @ParameterizedTest()
    @CsvSource({"500, 200, 300", "100, 100, 0", "1000, 1, 999"})
    void withdrawUpdatesBalance(int depositAmount, int withdrawAmount, int expectedBalance) throws BalanceLimitException, NegativeValueException {
        Accountque account = new Accountque();
        account.deposit(depositAmount);
        account.withdraw(withdrawAmount);
        String lastLine = lastTransactionLine(account.printStatement());
        Assertions.assertTrue(lastLine.contains(String.valueOf(expectedBalance)));
    }

    @ParameterizedTest()
    @CsvSource({"300", "75", "1"})
    void withdrawRecordsNegativeAmount(int amount) throws BalanceLimitException, NegativeValueException {
        Accountque account = new Accountque();
        account.deposit(amount);
        account.withdraw(amount);
        String lastLine = lastTransactionLine(account.printStatement());
        Assertions.assertTrue(lastLine.contains("-" + amount));
    }

    @ParameterizedTest()
    @CsvSource({"0", "-1", "-100"})
    void withdrawNonPositiveAmountThrowsException(int amount) {
        Accountque account = new Accountque();
        Assertions.assertThrows(NegativeValueException.class, () -> account.withdraw(amount));
    }

    @ParameterizedTest()
    @CsvSource({"0", "-5", "-999"})
    void withdrawExceptionCarriesValue(int amount) {
        Accountque account = new Accountque();
        NegativeValueException ex = Assertions.assertThrows(NegativeValueException.class, () -> account.withdraw(amount));
        Assertions.assertEquals(amount, ex.getValue());
    }

    @Test
    void negativeWithdrawTakesPriorityOverLimitCheck() {
        Accountque account = new Accountque(1000);
        Assertions.assertThrows(NegativeValueException.class, () -> account.withdraw(-1));
    }

    @ParameterizedTest()
    @CsvSource({"0", "-500", "100"})
    void constructorSetsLimit(int limit) {
        Assertions.assertEquals(limit, new Accountque(limit).getLimit());
    }

    @ParameterizedTest()
    @CsvSource({"0", "-200", "50"})
    void setLimitChangesLimit(int newLimit) {
        Accountque account = new Accountque(0);
        account.setLimit(newLimit);
        Assertions.assertEquals(newLimit, account.getLimit());
    }

    @ParameterizedTest()
    @CsvSource({"0, 100, 200", "0, 0, 1", "-50, 0, 60"})
    void withdrawBelowLimitThrowsException(int limit, int initialDeposit, int withdrawAmount) throws NegativeValueException {
        Accountque account = new Accountque(limit);
        if (initialDeposit > 0) account.deposit(initialDeposit);
        Assertions.assertThrows(BalanceLimitException.class, () -> account.withdraw(withdrawAmount));
    }

    @ParameterizedTest()
    @CsvSource({"0, 100, 200", "0, 50, 51", "-10, 0, 15"})
    void balanceUnchangedAfterRefusedWithdrawal(int limit, int initialDeposit, int withdrawAmount) throws NegativeValueException {
        Accountque account = new Accountque(limit);
        if (initialDeposit > 0) account.deposit(initialDeposit);
        Assertions.assertThrows(BalanceLimitException.class, () -> account.withdraw(withdrawAmount));
        String lastLine = lastTransactionLine(account.printStatement());
        Assertions.assertTrue(lastLine.contains(String.valueOf(initialDeposit)) || account.printStatement().equals("DATE\tAMOUNT\tBALANCE\n"));
    }

    @ParameterizedTest()
    @CsvSource({"0, 0, -1", "-50, 0, -60"})
    void exceptionCarriesAttemptedBalanceAndLimit(int limit, int initialDeposit, int expectedAttempted) throws NegativeValueException {
        Accountque account = new Accountque(limit);
        if (initialDeposit > 0) account.deposit(initialDeposit);
        int withdrawAmount = initialDeposit - expectedAttempted;
        BalanceLimitException ex = Assertions.assertThrows(BalanceLimitException.class, () -> account.withdraw(withdrawAmount));
        Assertions.assertEquals(expectedAttempted, ex.getAttemptedBalance());
        Assertions.assertEquals(limit, ex.getLimit());
    }

    @Test
    void printStatementAlwaysStartsWithHeader() {
        Assertions.assertTrue(new Accountque().printStatement().startsWith("DATE"));
    }

    @ParameterizedTest()
    @CsvSource({"0, 1", "1, 2", "3, 4"})
    void printStatementLineCountMatchesOperations(int deposits, int expectedLines)
            throws NegativeValueException {
        Accountque account = new Accountque();
        for (int i = 0; i < deposits; i++) account.deposit(100);
        long lineCount = account.printStatement().lines().filter(l -> !l.isBlank()).count();
        Assertions.assertEquals(expectedLines, lineCount);
    }

    private String lastTransactionLine(String statement) {
        String[] lines = statement.split("\n");
        for (int i = lines.length - 1; i >= 0; i--) {
            if (!lines[i].isBlank()) return lines[i];
        }
        return "";
    }
}
