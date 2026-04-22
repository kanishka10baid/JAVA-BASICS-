import java.util.*;
class pallindrom
{
    public static void main()
    
    {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        int t=a.nextInt();
        int m=0;
        int d=t;
        while(t!=0){
            int c=t%10;
            m=m*10+c;
            t=t/10;
    }
    System.out.println("The reversed number :"+ m);
    if(d==m)
    System.out.println("The reversed number "+ m+" is a pallindrom");
    }
}
