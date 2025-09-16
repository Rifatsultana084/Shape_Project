
import java.util.Scanner;

public class DrawingCanvas {
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
       boolean isRunning=true;
       while(isRunning=true){

        System.out.println("1. CIRCLE");
        System.out.println("2. RECTANGLE");
        System.out.println("3. SQUARE");
        System.out.println("4. TRIANGLE");
 System.out.print("Enter the Shape you want Area of: ");
 int shape = sc.nextInt();
switch (shape) {
  case 1 -> {
      System.out.println("    Circle");
      System.out.println("----------------");
      Circle c=new Circle();
      c.draw();
      c.calculateArea();
        }
  case 2 -> {
      System.out.println("   Rectangle");
      System.out.println("----------------");
      Rectangle r= new Rectangle();
      r.draw();
      r.calculateArea();
        }
  case 3 -> {
      System.out.println("     Square");
      System.out.println("----------------");
      Square s= new Square();
      s.draw();
      s.calculateArea();
        }
  case 4 -> {
      System.out.println("    Triangle");
      System.out.println("----------------");
      Triangle t= new Triangle();
      t.draw();
      t.calculateArea();
        }
    case 5 -> {
        System.out.println("      Exit");
        System.out.println("----------------");
        isRunning=false;
        }

     default -> System.out.println("Invalid Input");
  
}
       }
       

    }
}
