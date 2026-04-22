import java.util.*;
class pricediscount
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the price :");
        float m=a.nextFloat();
        if(m<=3000)
        System.out.println("You have recieved a discount of 5%. So the price becomes"+(m*95/100));
        else if(m>=5000)
        System.out.println("You have recieved a discount of 10%. So the price becomes"+(m*90/100));
        else
        System.out.println("You have not recieved any discount.");
        }
}