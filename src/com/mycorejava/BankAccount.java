package com.mycorejava;

public class BankAccount {
	static int accountno;
	String holdername;
	long mobile;
	String IFSCcode;
	double Balance;
	
	static void random() {
		BankAccount d = new BankAccount();
		d.accountno=101;
		d.holdername="Varshitha";
		d.mobile=9876543210L;
		d.IFSCcode="SBI101AV0115";
		d.Balance=520000.00;
		d.Display();
		
		BankAccount d1 = new BankAccount();
		d1.holdername="Ashitha";
		d1.mobile=9876543211L;
		d1.IFSCcode="SBI102VA0111";
		d1.Balance=620000.00;
		d.accountno=accountno+1;
		d1.Display();	
		
	}

	public static void main(String[] args) {
		 	
      random();
	}
	void Display()
	{
		System.out.println("Account number :"+accountno);
		System.out.println("Holder Name :"+holdername);
		System.out.println("IFSCcode :"+IFSCcode);
		System.out.println("Mobile Number :"+mobile);
		System.out.println("Balance :"+Balance);
		
	}

	
}
