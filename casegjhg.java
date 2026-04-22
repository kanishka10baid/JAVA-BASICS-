import java.util.*;
class casegjhg
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        int m=a.nextInt();
        switch(m){
        case 1:
        if(m%1==0 && m%m==0)
        System.out.println("It is a prime number");
        else
        System.out.println("It is not a prime number");
        break;
        case 2:
        System.out.println("Enter the number :");
        int n=a.nextInt();
        int fact=1;
        for( int i=1;i<=n;i++)
        {
            fact=fact*i;
        }
        
        System.out.println("The factorial of the no. is :" +fact);
        break;
        default:
    System.out.println("Invalid");
        }
}
}