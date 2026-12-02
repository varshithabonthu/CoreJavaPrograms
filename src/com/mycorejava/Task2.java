package com.mycorejava;

public class Task2 {
	static {
		TestProgram tp = new TestProgram();
		statement1();
		statement2();
		tp.Hello();
		tp.World();
	}
	static void statement1(){
		System.out.println(" Static Block 1 ");
	}
	static void statement2(){
		System.out.println("Static Block 2 ");
	}
	void Hello() {
		System.out.println(" Instance Block 1");
	}
	void World() {
		System.out.println(" Instance Block 2");
	}
	
	public static void main(String[] args) {
		System.out.println(" Main Method");	

	}

}
