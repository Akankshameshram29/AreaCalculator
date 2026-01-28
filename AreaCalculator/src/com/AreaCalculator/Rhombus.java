package com.AreaCalculator;

public class Rhombus extends Shape {
    private double diagonal1;
    private double diagonal2;
    
    public Rhombus(double diagonal1, double diagonal2) {
    	if(diagonal1 <= 0 || diagonal2 <= 0) {
    		 throw new IllegalArgumentException("diagonals must be positive");
    	}
    	this.diagonal1 =  diagonal1;
    	this.diagonal2 = diagonal2;
    }
    public double calculateArea() {
    	return (diagonal1 * diagonal2)/2;
    }
}
