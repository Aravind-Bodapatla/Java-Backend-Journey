//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int coffeQuantity=15;
        double price=4.3;
        double bill=(coffeQuantity*price);
//        double AmountGiven=100.0;
//        System.out.println("Amount customer get back is " +(AmountGiven-coffeQuantity*price));
        if (bill>40.0){
            System.out.println("After discount you will need pay " +(bill-5.0));
        }
        else {
            System.out.println("The amount to be paid is " +bill);
        }
    }


}