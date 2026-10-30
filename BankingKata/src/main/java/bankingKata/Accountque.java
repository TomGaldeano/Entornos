package bankingKata;

import java.time.LocalDate;
import java.util.List;

public class Accountque {
    private int balance;
    private List<String[]> transacciones;
    public Accountque(){
        String[] tmp = {"DATE","AMOUNT","BALANCE"};
        this.transacciones.add(tmp);
    }

    void deposit(int cantidad){
        this.balance+=cantidad;
        LocalDate myObj = LocalDate.now(); // Create a date object
        String time = myObj.toString().replace("-",".");
        String[] tmp = {time,""+cantidad,""+this.balance};
        this.transacciones.add(tmp);
    }
    void withdraw(int cantidad){
        this.balance-=cantidad;
        LocalDate myObj = LocalDate.now(); // Create a date object
        String time = myObj.toString().replace("-",".");
        String[] tmp = {time,"-"+cantidad,""+this.balance};
        this.transacciones.add(tmp);
    }
    String printStatement(){
        String ans = "";
        for  String[] item


        return ans;
    }
}
