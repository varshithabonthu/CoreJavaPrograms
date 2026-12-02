package com.mycorejava;

public class Samplegc {
protected void finalize() throws Throwable{
		  System.out.println("finalize method caled!!");
	  }
void hello() {
	System.out.println("Hello Everyone");
	Samplegc gc4 = new Samplegc();
	System.out.println(gc4);
}
	public static void main(String[] args) {
		
		Samplegc gc1 = new Samplegc();
		Samplegc gc2 = new Samplegc();
		Samplegc gc3 = new Samplegc();
		System.out.println(gc1);//com.mycorejava.Samplegc@2b2fa4f7
		System.out.println(gc2);//com.mycorejava.Samplegc@1dbd16a6
		System.out.println(gc3);//com.mycorejava.Samplegc@7ad041f3
		
		//Nullifying the object
		gc1=null;
		
		//reassigning the objects
		
		gc3=gc2;
		
		System.out.println(gc1);//null
		System.out.println(gc2);//com.mycorejava.Samplegc@1dbd16a6
		System.out.println(gc3);//com.mycorejava.Samplegc@1dbd16a6
		
		//anonymous object
		new Samplegc().hello(); 
		
		System.out.println(gc2);
		System.out.println(gc3);
		
		System.gc();
		System.out.println("main method");
	}

}

//**output  com.mycorejava.Samplegc@2b2fa4f7
//com.mycorejava.Samplegc@1dbd16a6
//com.mycorejava.Samplegc@7ad041f3
//null
//com.mycorejava.Samplegc@1dbd16a6
//com.mycorejava.Samplegc@1dbd16a6
//Hello Everyone
//com.mycorejava.Samplegc@251a69d7
//com.mycorejava.Samplegc@1dbd16a6
//com.mycorejava.Samplegc@1dbd16a6
//main method
//finalize method caled!!
//finalize method caled!!
//finalize method caled!!
//finalize method caled!!
