import java.util.ArrayList;

public class Main {
    public static void main (String[] args){
    ArrayList<Customer>customer= new ArrayList();
    Customer kunde1= new Customer("ali","rezaei", "ali21");
    Customer kunde2= new Customer("mo","raei", "ami21");
    customer.add(kunde1);
    customer.add(kunde2);
    printCustomers(customer);// kald en static metod til den static.

    }
    public static void  printCustomers(ArrayList<Customer>customers){
        for(Customer kunde: customers){
            System.out.println(kunde.toString());
        }

    }

}
