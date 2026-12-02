package com.mycorejava;

public class BillingSystem {
	    
	public static void main(String[] args) {
		byte itemCount=5;
	    double itemPrice=500;
	    int discount=10;
	    char grade='A';
	    //calculate subtotal
	    double subtotal= itemCount*itemPrice;
	    //widening casting (int -> double) exactdiscount
	    double exactDiscount=discount;
	    //calculate the finalbill
	    double finalBill=(subtotal-(subtotal*exactDiscount/100));
	    //narrowing Casting (double -> int) roundedbill
	    int roundedBill= (int) finalBill;
	    //converting char -> ASCII value
	    int gradeCode=(int) grade;
	    
	    System.out.println("FinalBill"+ finalBill);
	    System.out.println("RoundedBill"+ roundedBill);
	    System.out.println("GradeCode"+ gradeCode);
	    
	    

	}

}
