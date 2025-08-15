public class Customer {


     private boolean isActive;
       private  double balance;

    public Customer(boolean isActive, double balance) {
        this.isActive = isActive;
        this.balance = balance;
    }

    public boolean isActive() {
        return isActive;
    }

    public double getBalance() {
        return balance;
    }

}
