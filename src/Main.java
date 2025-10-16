public class Main {
    public static void main(String[] args) {

        try{
            BankAccount account = new BankAccount("Michal david", 900);
            System.out.println(account.getBalance());
            account.deposit(100);
            System.out.println(account.getBalance());
            account.withdraw(100);
            System.out.println(account.getBalance());
            account.withdraw(-9999);


        }catch (Exception e){
            System.out.println(e);
        }






    }
}