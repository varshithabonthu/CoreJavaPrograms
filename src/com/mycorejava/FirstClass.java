package com.mycorejava;

public class FirstClass {

	public static void main(String[] args) throws ClassNotFoundException {
		System.out.println("Hello World Java is Started");
		Class.forName("java.lang.String");
		Class.forName("java.lang.System");
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Hello World Java is ended");
	}

}
