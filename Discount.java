import java.util.*;
class Discount
{
    public static void main()
    {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the price:");
        double m=a.nextDouble();
        if(m<=3000)
        System.out.println("You have recieved a discount of 5%,your total price becomes"+(m-(5.0/100*m)));
        else if(m>=5000)
        System.out.println("You have recieved a discount of 10%,your total price becomes"+(m-(10.0/100*m)));
    }
}