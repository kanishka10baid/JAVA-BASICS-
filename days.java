import java.util.*;
class days
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        int m=a.nextInt();
        switch(m){
        case 1:
        System.out.println("The day is Monday");
        break;
        case 2:
        System.out.println("The day is Tuesday");
        break;
        case 3:
        System.out.println("The day is Wednesday");
        break;
        case 4:
        System.out.println("The day is Thursdayday");
        break;
        case 5:
        System.out.println("The day is Friday");
        break;
        case 6:
        System.out.println("The day is Saturday");
        break;
        case 7:
        System.out.println("The day is Sunday");
        break;
        default:
    System.out.println("Invalid");
        }
}
}