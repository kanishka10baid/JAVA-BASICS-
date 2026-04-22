import java.util.*;
class vowel
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        //input for the character
        System.out.println("Enter a character");
        char c=sc.next().charAt(0);
        //convert character to lowercase
        c=Character.toLowerCase(c);
        //checking for vowel
        if(c=='a' || c=='e' || c=='i' || c=='o' ||c=='u')
            System.out.println(c+" is a vowel");

        else
            System.out.println(c+" is a consonant");
        }
    }