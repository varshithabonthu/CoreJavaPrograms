package com.mycorejava;

public class TestProgram {
	
	//static block
	static void statement1(){
		System.out.println(" Static Block 1 ");
	}
	
	//static block
	static void statement2(){
		System.out.println("Static Block 2 ");
	}
    
	//instance block
	void Hello() {
		System.out.println(" Instance Block 1");
	}
	
	//instance block
	void World() {
		System.out.println(" Instance Block 2");
	}
	public static void main(String[] args) {
		
		TestProgram tp = new TestProgram();
		statement1();
		statement2();
		tp.Hello();
		tp.World();
		System.out.println(" Main Method");
	}
		
 }
