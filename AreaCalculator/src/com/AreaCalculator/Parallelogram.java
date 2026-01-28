package com.AreaCalculator;

public class Parallelogram extends Shape{
    private double base;
    private double height;
    
    public Parallelogram(double base, double height) {
    	 if (base <= 0 || height <= 0) {
             throw new IllegalArgumentException("Base and Height must be positive");
         }
    	 this.base = base;
    	 this.height = height;
    }
    
    public double calculateArea() {
   	 return base * height;
    }
}
