import java.util.*;
class op
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        int m=a.nextInt();
        System.out.println("Enter the number :");
        int v=a.nextInt();
        System.out.println("Enter the operator number :");
        int n=a.nextInt();
        switch(n){
        case 1:
        System.out.println("Addition :"+(m+v));
        break;
        case 2:
        System.out.println("Subtraction :"+(m-v));
        break;
        case 3:
        System.out.println("Multiplication :"+(m*v));
        break;
        case 4:
        System.out.println("Division :"+(m/v));
        break;
        default:
        System.out.println("Invalid");
        }
}
}