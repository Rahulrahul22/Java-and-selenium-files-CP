
public class Student {

	
	private int rollNo;
	private String name;
	private static int count;
	public Student () {
}

	public Student (int rollNo ,String name) {
		this.rollNo=rollNo;
		this.name=name;
		count++;
		
	}
	
	public static void getStudentCount() {
		System.out.println("count="+count);
		
	}
	
	
	public String toString() {
	return "Rollno= "+rollNo+" , name="+name ;
	
	}
	
	static {
		System.out.println("static block");
	count =60;
	
	
	}
 
	
	public static void main(String[] args) {
		System.out.println("in main method");
		
		Student s1 =new Student(1,"Rahul");
		
		Student s2 =new Student(2,"anto");
		
		Student s3 =new Student(3,"saran");
	
	    Student.getStudentCount();
	
	}
	
}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	