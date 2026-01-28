package com.AreaCalculator;

public class Square extends Shape{
    private double side;
    
    public Square(double length) {
    	if(length <=0) {
    		throw new IllegalArgumentException("Length must be positive");
    	}
    	this.side = side;
    }
    
    public double calculateArea() {
    	return side * side;
    }
}
