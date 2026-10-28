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
    }
    void withdraw(int cantidad){
        LocalDate myObj = LocalDate.now(); // Create a date object
        String time = myObj.toString().replace("-",".");
    }
    String printStatement(){
        String ans = "";
        this.transacciones.forEach(item->{

        });
        return ans;
    }
}
