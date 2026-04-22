import java.util.*;
class armstrom
{
    public static void main()
    {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        int t=a.nextInt();
        double m=0;
        int d=t;
        while(t!=0){
            int c=t%10;
            m=m+(Math.pow(c,3));
            t=t/10;
    }
    System.out.println("The number "+ m);
    if(d==m)
    System.out.println("The number "+ m+"is a armstrong");
    }
}
