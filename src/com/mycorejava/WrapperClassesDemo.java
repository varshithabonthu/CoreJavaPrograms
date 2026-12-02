package com.mycorejava;

public class WrapperClassesDemo {
	Byte b1=10;
	Short s1=20;
	Integer i1=30;
	int i2=i1;
	int i3=b1;
	int i4=s1;
	
	
	public static void main(String[] args) {
		WrapperClassesDemo W1= new WrapperClassesDemo();
		
		System.out.println(W1.i2);
		System.out.println(W1.i3);
		System.out.println(W1.i4);
		
	}

}
