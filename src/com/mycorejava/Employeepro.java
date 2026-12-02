package com.mycorejava;

public class Employeepro {
	static int empId;
	String empname;
	long mobileno;
	String deptname;
	float base_sal;
	float total_sal;
	int age;
	boolean active;
	String gender;
	float bonus;
	
	static void Details() {
		Employeepro Ep=new Employeepro();
		Ep.empId=101;
		Ep.empname="Abhiram";
		Ep.mobileno=7794925309L;
		Ep.deptname="Developer";
		Ep.base_sal=75000;
		Ep.age=22;
		Ep.active=true;
		Ep.gender="male";
		Ep.bonus=10000;
		Ep.Totalsalary(Ep.base_sal,Ep.bonus);
		Ep.Display();
		
		Employeepro Ep2=new Employeepro();
		Ep2.empname="Varshitha";
		Ep2.mobileno=8639336047L;
		Ep2.deptname="SystemEngineer";
		Ep2.base_sal=70000;
		Ep2.age=21;
		Ep2.active=true;
		Ep2.gender="female";
		Ep2.bonus=7000;
		Ep.empId=empId+1;
		Ep2.Totalsalary(Ep2.base_sal,Ep2.bonus);
		Ep2.Display();
		
		Employeepro Ep3=new Employeepro();
		Ep3.empname="Varshitha";
		Ep3.mobileno=8639336047L;
		Ep3.deptname="Tester";
		Ep3.base_sal=55000;
		Ep3.age=22;
		Ep3.active=false;
		Ep3.gender="male";
		Ep3.bonus=5000;
		Ep.empId=empId+1;
		Ep3.Totalsalary(Ep3.base_sal,Ep3.bonus);
		Ep3.Display();
	}
	
	float Totalsalary(float base_sal,float bonus) {
		
		return(base_sal+bonus);
		
	}

	public static void main(String[] args) {
		
      Details();
		
	}
	void Display() {
		
		System.out.println("Employee ID :"+empId);
		System.out.println("Employee Name :"+empname);
		System.out.println("Mobile Number :"+mobileno);
		System.out.println("Department Name:"+deptname);
		System.out.println("Base Salary:"+base_sal);
		System.out.println("Age:"+age);
		System.out.println("Active:"+active);
		System.out.println("Gender:"+gender);
		System.out.println("Bonus:"+bonus);
		System.out.println("TotalSalary:"+Totalsalary(base_sal, bonus));	
		
	}

}
