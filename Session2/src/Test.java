
public class Test {

	
	
	 public static void main(String[] args) {
	    Student s1 =new Student(1,"rahul");
		System.out.println(s1.getrollno());
		System.out.println(s1.getname());
		
		
		
		
		Student  s2=s1;
		s1=new Student(2,"priya");
	}
}
