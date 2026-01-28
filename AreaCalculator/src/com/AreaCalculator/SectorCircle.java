package com.AreaCalculator;

public class SectorCircle extends Shape{
   private static final double PI = 3.14159;
   private double radius;
   private int angle;
   
   public SectorCircle(double radius, int angle) {
	   if (radius <= 0) {
           throw new IllegalArgumentException("Radius must be positive");
       }
       if (angle <= 0 || angle > 360) {
           throw new IllegalArgumentException("Angle must be between 0 and 360");
       }
	   this.radius = radius;
	   this.angle = angle;
   }
   
   public double calculateArea() {
	   return (angle /360) * PI * radius * radius;
   }
}
