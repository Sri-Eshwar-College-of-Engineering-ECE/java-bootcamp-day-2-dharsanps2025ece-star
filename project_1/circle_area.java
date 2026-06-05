package project_1;
import java.util.Scanner;

class Circle {
 float radius;

 void calculateArea() {
     float pi = 3.14f; // local variable
     float area = pi * radius * radius;
     System.out.println("Radius = " + radius);
     System.out.println("Area = " + area);
 }

 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     Circle c = new Circle();
     System.out.print("Enter Radius: ");
     c.radius = sc.nextFloat();
     c.calculateArea();
     sc.close();
 }
}
