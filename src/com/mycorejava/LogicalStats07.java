package com.mycorejava;
import java.util.Scanner;
public class LogicalStats07 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Year : ");
        int year=sc.nextInt();
        
        if(year%4==0) {
        	System.out.println("It is a Leap Year");
        	if(year%100==0){
        		System.out.println("It is a Leap Year");
        		if(year%400==0) {
        			System.out.println("It is a Leap Year");
        		}else {
        			System.out.println("It is not a Leap Year");
        		}
        	}else {
        		System.out.println("It is not a Leap Year");
        	}
        }else {
        	System.out.println("It is not a Leap Year");
        }
	}

}
