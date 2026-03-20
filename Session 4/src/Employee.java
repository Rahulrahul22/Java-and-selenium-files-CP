import java.util.TreeSet;

public class Employee implements Comparable{

	
	
	int empId;
	String empName;
	public Employee() {}
	public Employee(int empId, String empName) {
		super();
		this.empId = empId;
		this.empName = empName;
	}
	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", empName=" + empName + "]";
	}
	@Override
	public int compareTo(Object o) {
		// TODO Auto-generated method stub
		int id1 = this.empId;
		Employee e =(Employee)o;
		int id2 = e.empId;
		if(id1<id2) 
			return -1;
			
		else if(id1>id2)
			return +1;
		else 
		return 0;
		
		
		

	}
	
	
	public static void main(String[] args) {
		Employee e1 =new Employee(121,"rahul");
		Employee e2 =new Employee(122,"rojar");
		Employee e3 =new Employee(123,"sanjay");
		Employee e4 =new Employee(11,"saran");
		Employee e5 =new Employee(13,"varun");
		
		TreeSet<Employee> t = new TreeSet<Employee>(new MyComp());
		
		t.add(e1);
		t.add(e2);
		t.add(e3);
		t.add(e4);
		t.add(e5);
		
		System.out.println(t);
	}
	
	
}
