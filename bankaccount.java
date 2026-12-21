public class bankaccount {
    private double balance;

    public  void deposit(double amount){
        if(amount > 0){
            balance = balance + amount;
            System.out.println("Amount deposite:" + amount);
        }else{
            System.out.println("Invalid deposit amount");
        }

    }
    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance = balance - amount;
            System.out.println("Amount withdraw:" + amount);
        }else{
            System.out.println("Insuffcient amount");
        }
    }
    public void displaybalance(){
        System.out.println("Current balance:" + balance);

    }
    public static void main(String[] args){
        bankaccount account = new bankaccount();
        account.deposit(50000);
        account.withdraw(2000);
        account.displaybalance();
    }
}                 
