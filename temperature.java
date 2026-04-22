import java.util.*;
class temperature
{
    public static void main()
    {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the temperature in farenheit :");
        int r=a.nextInt();
        double ar=((r-32)/9)*5;
        System.out.println("The temperature in degree celcius is :"+ar);
    }
}