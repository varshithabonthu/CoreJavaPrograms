package com.mycorejava;
import java.util.Scanner;
public class LogicalStats02 {

	public static void main(String[] args) {
		Scanner sc =  new Scanner(System.in);
		
		String s1="java123";
		System.out.println("Enter second string : ");
		
		String s2= sc.nextLine();
		
		if (s1.equals(s2)) {
			System.out.println("Access Granted !!");
		}
		else {
			System.out.println(" Access Denied !!");
		}
	}

}
