import java.util.*;
class switchcasee
{
        public static void main()
        {
        Scanner a=new Scanner(System.in);
        System.out.println("Enter the number :");
        double number1=a.nextInt();
        System.out.println("Enter the number :");
        double number2=a.nextInt();
        System.out.println("Enter YOUR CHOICE :");
        char o=a.next().charAt(0);
        double result=0.0;
        
        switch(o) 
        {
            case '+':
                result = number1 + number2;
                break;
            case '-':
                result = number1 - number2;
                break;
            case '*':
                result = number1 * number2;
                break;
            case '/':
                if (number2 != 0) {
                    result = number1 / number2;
                } else {
                    System.out.println("Error: Division by zero!");
                }
                break;
            default:
                System.out.println("Invalid operator!");
        }
    

        System.out.println(result);
    }
}