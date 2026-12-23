package com.mycorejava;
import java.util.Scanner;
public class LogicalStats06 {

	public static void main(String[] args) {
	     Scanner sc = new Scanner(System.in);
	     
	     System.out.println("Enter no of units consumed : ");
	     int units=sc.nextInt();
	     double bill;
	     if(units<= 50) {
	    	 bill=units*0.50;
	     }else if (units<=150) {
	    	 bill=50*0.50 + (units-50)*0.75;
	     }else if (units<=250) {
	    	 bill=(50*0.50)+(100*0.75)+(units-150)*1.20;
	     }else {
	    	 bill=(50*0.50)+(100*0.75)+(100*1.20)+(units-250)*1.50;
	     }
         System.out.println("Electricity Bill : "+bill);
	}
    
}
