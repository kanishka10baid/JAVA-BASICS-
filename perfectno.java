import java.util.*;
class perfectno
{
    public static void main()
    {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        int t=a.nextInt();
        int i=1;
        int sum=0;
        while(i<t){
            if(t%i==0)
            sum=sum+i;
            i++;
        }
    System.out.println("The number "+ sum);
    if(sum==t)
    System.out.println("The number "+ t+"is a perfect no.");
    }
}
