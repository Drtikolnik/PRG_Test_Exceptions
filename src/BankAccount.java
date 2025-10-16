public class BankAccount {

    private String owner;
    private int accountNumber;
    private Double balance;

    public BankAccount(String owner, double balance) {
        setOwner(owner);
        //setAccountNumber(accountNumber);
        setBalance(balance);
    }



    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }else {
            setBalance(getBalance() + amount);
        }

    }

    public void withdraw(double amount) throws InssuficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero");
        }else if (getBalance() <= amount){
            throw new InssuficientFundsException();
        }else{
            setBalance(getBalance() - amount);
        }

    }

    public String balance() {
        return getBalance().toString();
    }







    public void setOwner(String owner) {
        try {
            this.owner = owner;
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setAccountNumber(int accountNumber) {
        if (accountNumber < 0) {
            throw new IllegalArgumentException("Account number must be greater than zero");
        }else{
            //try{
                this.accountNumber = accountNumber;
            //}catch (IllegalArgumentException e) {
            //    throw new IllegalArgumentException("Account number has to be a number");
            //}

        }


    }

    public void setBalance(double balance) {

        if (balance < 0) {
            throw new IllegalArgumentException("Balance must be greater than zero");
        }else{
            //try{
                this.balance = balance;
           //}catch (IllegalArgumentException e) {
           //    throw new IllegalArgumentException("Balance has to be a number");
           //}

        }


    }




    public String getOwner() {
        return owner;
    }
    public int getAccountNumber() {
        return accountNumber;
    }
    public Double getBalance() {
        return balance;
    }
}
