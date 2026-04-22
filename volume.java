import java.util.*;
class volume
{
    public static void main()
    {
        double r,h,v;
        Scanner sc=new Scanner(System.in);
        System.out.println("Volume of a sphere");
        System.out.println("Volume of a cylinder");
        System.out.println("Volume of a cone ");
        System.out.println("Enter sphere/cylinder/cone");
        String ch=sc.next();
        switch(ch)
        {
            case "sphere":
            case "SPHERE":
                System.out.println("Enter the radius");
                r=sc.nextDouble();
                v=4.0/3 * 3.14*r*r*r;
                System.out.println("Volume of sphere is"+ v);
                break;
            case "cylinder":
            case "CYLINDER":
                System.out.println("Enter the radius");
                r=sc.nextDouble();
                System.out.println("Enter the height");
                h=sc.nextDouble();
                v=3.14*r*r*h;
                System.out.println("Volume of cylinder is "+ v);
                break;
            case "cone":
            case "CONE":
                System.out.println("Enter the radius");
                r=sc.nextDouble();
                System.out.println("Enter the height");
                h=sc.nextDouble();
                v=3.14*r*r*h/3;
                System.out.println("Volume of cone is "+ v);
                break;  
            default:
                System.out.println("Wrong choice");
        }
    }
}