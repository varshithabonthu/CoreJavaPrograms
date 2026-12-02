package com.mycorejava;

public class Task3 {
	static void statement1(){
		System.out.println(" Static Block 1 ");
		statement2();
		
	}
	static void statement2(){
		System.out.println("Static Block 2 ");
		
	}
	void statement3() {
		System.out.println(" Instance Block 1");
		statement4();
		
	}
	void statement4() {
		System.out.println(" Instance Block 2");
		statement1();
	}

	public static void main(String[] args) {
		Task3 tp = new Task3();
		tp.statement3();
		System.out.println(" Main Method");	
	}

}
