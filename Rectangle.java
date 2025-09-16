
import java.util.Scanner;

class Rectangle implements Shape{
    Scanner sc=new Scanner(System.in);
    

    @Override
    public void draw() {
       System.out.println("Rectangle is Drawn");

    }

    @Override
    public void calculateArea() {
        System.out.print("Enter the length:");
        double length=sc.nextDouble();
        System.out.print("Enter the width:");
    double width=sc.nextDouble();
        double cal=length*width;
       System.out.println(cal);
    }
    

    

    
}
