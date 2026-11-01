package bankingKata;

public class NegativeValueException extends Exception {

    private final int value;

    public NegativeValueException(int value) {
        super("Amount must be a positive integer, but got: " + value);
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
