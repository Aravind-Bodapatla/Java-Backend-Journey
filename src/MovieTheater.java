public class MovieTheater
{
    public static void main(String[] args) {
        int age=25;
        double price=10.00;
        if(age>=60)
        {
            System.out.println("You will be  getting the Senior price to be paid is $10.0");
        }
        else if(age<=12)
        {
            System.out.println("You will be getting the Child price to be paid is $8.0");
        }
        else {
            System.out.println("You will need to pay the standard of $15");
        }
    }
}
