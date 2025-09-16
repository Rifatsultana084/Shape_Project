import java.util.Scanner;



public class Triangle implements Shape{
    



    Scanner sc=new Scanner(System.in);
    

    @Override
    public void draw() {
       System.out.println("Triangle is Drawn");

    }

    @Override
    public void calculateArea() {
        System.out.println("Enter the base:");
        double base=sc.nextDouble();
        System.out.println("Enter the hight:");
    double hight=sc.nextDouble();
        double cal= .5*(base*hight);
       System.out.println("The Area is:"+cal);
    }
    

    

    
}

    

