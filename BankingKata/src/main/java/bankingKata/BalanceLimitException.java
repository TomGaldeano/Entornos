package bankingKata;


public class BalanceLimitException extends Exception {

    private int attemptedBalance;
    private int limit;

    public BalanceLimitException(int attemptedBalance, int limit) {
        super("Operation would set balance to " + attemptedBalance
                + ", which is below the account limit of " + limit + ".");
        this.attemptedBalance = attemptedBalance;
        this.limit = limit;
    }

    public int getAttemptedBalance() {
        return attemptedBalance;
    }

    public int getLimit() {
        return limit;
    }
}
