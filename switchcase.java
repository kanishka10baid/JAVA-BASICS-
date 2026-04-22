import java.util.*;
class switchcase
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        int m=a.nextInt();
        switch(m){
        case 1:
        System.out.println(Math.sqrt(9));
        break;
        case 2:
        System.out.println(Math.abs(126.4));
        break;
        case 3:
        System.out.println(Math.rint(56.7));
        break;
        case 4:
        System.out.println("Enter the number :");
        int n=a.nextInt();
        if(n>=0 && n<=1)
        System.out.println(n);
        else
        System.out.println("The no. is not valid");
        break;
        default:
    System.out.println("Invalid");
        }
}
}