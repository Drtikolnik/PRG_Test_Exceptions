import java.util.ArrayList;

public class Bank {
    private ArrayList<BankAccount> accounts;

    public Bank(ArrayList<BankAccount> accounts) {}



    public void add(BankAccount account){
        accounts.add(account);
    }

    public void transfer(BankAccount source, BankAccount destination, double amount) throws InssuficientFundsException{
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }else if (source.getBalance() <= amount){
            throw new InssuficientFundsException();
        }else{
            source.setBalance(source.getBalance() - amount);
            destination.setBalance(destination.getBalance() + amount);
        }

    }



}
