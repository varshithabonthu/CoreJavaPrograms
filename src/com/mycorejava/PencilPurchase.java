package com.mycorejava;

public class PencilPurchase {

	public static void main(String[] args) {
		int PriceofPencil=7;
		int balance=100;
		int PencilPurchased=balance/PriceofPencil;
		int remainingbalance=balance%PriceofPencil;
		
		System.out.println("Price of One Pencil :"+PriceofPencil);
		System.out.println("Avaliable Amount of an User :"+balance);
		System.out.println("Number of Pencils Purchased :"+PencilPurchased);
		System.out.println("Remaining Balance :"+remainingbalance);
		

	}

}
