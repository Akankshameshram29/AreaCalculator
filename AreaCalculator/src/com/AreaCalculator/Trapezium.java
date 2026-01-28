package com.AreaCalculator;

public class Trapezium  extends Shape{
  private double base1;
  private double base2;
  private double height;
  
  public Trapezium(double base1,double base, double height) {
	  if(base1 <= 0 || base2 <=0 || height <=0) {
		  throw new IllegalArgumentException("Length and width must be positive");
	  }
	  this.base1 = base1;
	  this.base2 = base2;
	  this.height = height;
   }

  @Override
  public double calculateArea() {
	  return 0.5 * (base1 + base2 ) * height;
  }
}
