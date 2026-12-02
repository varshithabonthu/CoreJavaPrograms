package com.mycorejava;
import java.math.BigInteger;
import java.math.BigDecimal;

public class WrapperClassDemo {

	public static void main(String[] args) {
		
		BigInteger num1= new BigInteger("100");
		BigInteger num2= new BigInteger("50");
		
		System.out.println("Largest Nunmber = "+num1.max(num2));
		System.out.println("Addition = "+num1.add(num2));
		System.out.println("subtraction = "+num1.subtract(num2));
		System.out.println("Multiplication = "+num1.multiply(num2));
		System.out.println("Division = "+num1.divide(num2));
		
		BigDecimal bd1= new BigDecimal("9876543210.1234567809");
		BigDecimal bd2= new BigDecimal("8639336047.7794925309");
		
		System.out.println("Largest Nunmber = "+bd1.max(bd2));
		System.out.println("Addition = "+bd1.add(bd2));
		System.out.println("subtraction = "+bd1.subtract(bd2));
		System.out.println("Multiplication = "+bd1.multiply(bd2));
		
	}

}
