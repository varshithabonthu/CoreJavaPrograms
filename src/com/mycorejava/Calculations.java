package com.mycorejava;

public class Calculations {
	 static int a=10;
	 static int b=5;
	 
     static int add(){
		 
		return a+b;
	 }
	 static int sub() {
		 
		 return a-b;
	 }
	 static int mul() {
		 
		 return a*b;
	 }
	 static int div() {
		 
		 return a/b;
	 }
	 static  int mod() {
		 
		 return a%b;
	 }

	public static void main(String[] args) {
		System.out.println("Addition :"+add());
        System.out.println("Subtraction :"+sub());
        System.out.println("Multiplication :"+mul());
        System.out.println("Division :"+div());
        System.out.println("Modulus :"+mod());
        
	}

}
