
import java.util.Scanner;

class Circle implements Shape {
   
  Scanner sc=new Scanner(System.in);
  
  //int base=sc.nextInt();
 

    @Override
    public void draw() {
        System.out.println("Circle is drawn");      
    }

    @Override
    public void calculateArea() {
      System.out.print("Enter the Radius:");
       double rad=sc.nextDouble();
       double cal= pie *(rad*rad);
       System.out.println("The Area is:"+cal);
       
    }

    
    

    
}
