
import java.util.Scanner;
public class Square implements Shape{
    



    Scanner sc=new Scanner(System.in);
    
   // double width=sc.nextDouble();

    @Override
    public void draw() {
       System.out.println("Square is Drawn");

    }

    @Override
    public void calculateArea() {
        System.out.print("Enter the length:");
         double length=sc.nextDouble();
        double cal=length*length;
       System.out.println("The Area is:"+cal);
    }
    

    

    
}


