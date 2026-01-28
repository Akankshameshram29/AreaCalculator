package com.AreaCalculator;

public class Circle extends Shape{
	 private double radius;
	 private static final double PI = 3.14159;
	 
	 public Circle(double radius) {
	        if (radius <= 0) {
	            throw new IllegalArgumentException("Radius must be positive");
	        }
	        this.radius = radius;
	    }
     
	 public double calculateArea() {
	        return PI * radius * radius;
	 }
    
}
