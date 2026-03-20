import java.util.Scanner;

public class Employee1 {
	
	private int empId;
	private String empName;
	private float empSalary;
	
	public Employee1() {
	System.out.println("default con");
	empId =111;
	empName="Rahul";
	empSalary=42323.32f;
	}
	
	public Employee1(int i,String n,float s) {
		empId=i;
		empName=n;
		empSalary=s;
	}	
	public String toString() {
		return "id= "+empId+"  name= "+empName+"  salary= "+empSalary;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//
//		Employee1 e=new Employee1();
//		System.out.println(e);
	Scanner s =new Scanner(System.in);
	int id=s.nextInt();
	String name=s.next();
	float sal =s.nextFloat();
	
	Employee1 e=new Employee1(id,name,sal);
	System.out.println(e);
	}

}
