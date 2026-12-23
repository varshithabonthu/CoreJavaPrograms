package com.mycorejava;
import java.util.Scanner;
public class LogicalStats04 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age : ");
		int age= sc.nextInt();
		 if (age>= 18) {
			 System.out.println("You are eligible to vote");
			 
			if (age >=60) {
				System.out.println("you are eligible for senior citizen Benifits");
			}
		 }else {
			 System.out.println("you are not eligible to vote");
		 }
	}

}
