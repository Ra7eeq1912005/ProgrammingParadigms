import  java.util.* ;
public class App {



    public static void main(String[] args) throws Exception {
        List<Customer> customers=new ArrayList<Customer> ();
           System.out.println( balanceSum( customers));
    }
     

    static public double balanceSum(List<Customer> customers){
        double totalBalance=0;
        totalBalance=customers.stream().filter(customer->customer.isActive() ).mapToDouble(customer->customer.getBalance()).sum();
        return totalBalance;
    }



}
