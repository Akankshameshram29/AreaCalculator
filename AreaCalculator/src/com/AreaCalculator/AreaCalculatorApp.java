package com.AreaCalculator;

import java.util.Scanner;

public class AreaCalculatorApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Shape shape = null;

        System.out.println("---- AREA CALCULATOR ----");
        System.out.println("Choose a shape:");
        System.out.println("1. Circle");
        System.out.println("2. Square");
        System.out.println("3. Rectangle");
        System.out.println("4. Parallelogram");
        System.out.println("5. Rhombus");
        System.out.println("6. Trapezium");
        System.out.println("7. Sector of Circle");
        System.out.println("8. Triangle");

        int choice = sc.nextInt();

        switch (choice) {

            case 1 -> {
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();
                shape = new Circle(r);
            }

            case 2 -> {
                System.out.print("Enter side length: ");
                double side = sc.nextDouble();
                shape = new Square(side);
            }

            case 3 -> {
                System.out.print("Enter length: ");
                double l = sc.nextDouble();
                System.out.print("Enter width: ");
                double w = sc.nextDouble();
                shape = new Rectangle(l, w);
            }

            case 4 -> {
                System.out.print("Enter base: ");
                double base = sc.nextDouble();
                System.out.print("Enter height: ");
                double height = sc.nextDouble();
                shape = new Parallelogram(base, height);
            }

            case 5 -> {
                System.out.print("Enter diagonal 1: ");
                double d1 = sc.nextDouble();
                System.out.print("Enter diagonal 2: ");
                double d2 = sc.nextDouble();
                shape = new Rhombus(d1, d2);
            }

            case 6 -> {
                System.out.print("Enter base 1: ");
                double b1 = sc.nextDouble();
                System.out.print("Enter base 2: ");
                double b2 = sc.nextDouble();
                System.out.print("Enter height: ");
                double h = sc.nextDouble();
                shape = new Trapezium(b1, b2, h);
            }

            case 7 -> {
                System.out.print("Enter radius: ");
                double r = sc.nextDouble();
                System.out.print("Enter angle (in degrees): ");
                int angle = sc.nextInt();
                shape = new SectorCircle(r, angle);
            }

            case 8 -> {
                System.out.print("Enter base: ");
                double base = sc.nextDouble();
                System.out.print("Enter height: ");
                double height = sc.nextDouble();
                shape = new Triangle(base, height);
            }

            default -> {
                System.out.println("Invalid choice");
                System.exit(0);
            }
        }

        double area = shape.calculateArea();
        System.out.println("Calculated Area = " + area);

        sc.close();
    }
}
