package bankingKata;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Accountque {

    private int balance;
    private int limit;
    private List<String[]> transacciones;
    public Accountque(int limit) {
        this.limit = limit;
        this.transacciones = new ArrayList<>();
        String[] tmp = {"DATE", "AMOUNT", "BALANCE"};
        this.transacciones.add(tmp);
    }

    public Accountque() {
        this(0);
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public void deposit(int cantidad) throws NegativeValueException {
        if (cantidad <= 0) {
            throw new NegativeValueException(cantidad);
        }
        this.balance += cantidad;
        LocalDate myObj = LocalDate.now();
        String time = myObj.toString().replace("-", ".");
        String[] tmp = {time, "" + cantidad, "" + this.balance};
        this.transacciones.add(tmp);
    }

    public void withdraw(int cantidad) throws BalanceLimitException, NegativeValueException {
        if (cantidad <= 0) {
            throw new NegativeValueException(cantidad);
        }
        int newBalance = this.balance - cantidad;
        if (newBalance < this.limit) {
            throw new BalanceLimitException(newBalance, this.limit);
        }
        this.balance = newBalance;
        LocalDate myObj = LocalDate.now();
        String time = myObj.toString().replace("-", ".");
        String[] tmp = {time, "-" + cantidad, "" + this.balance};
        this.transacciones.add(tmp);
    }

    public String printStatement() {
        String ans = "";
        for (String[] item : this.transacciones) {
            ans += item[0] + "\t" + item[1] + "\t" + item[2] + "\n";
        }
        return ans;
    }
}
