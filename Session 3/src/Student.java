
public class Student extends Object implements Cloneable {

	
	
	  private int rn;
	  private String nm;
	  private Course course;
	  
	  public Student() {}


	public Student(int rn, String nm,Course course) {
		super();
		this.rn = rn;
		this.nm = nm;
		this.course=course;
	}


	@Override
	public String toString() {
		return "Student [rn=" + rn + ", nm=" + nm + ", course= "+course+"]";
	}
	  
	  
	  @Override
	protected Object clone() throws CloneNotSupportedException {
		Student student =(Student)super.clone();
		student.course =(Course)course.clone();
		return student;
	}


	public static void main(String[] args) throws CloneNotSupportedException {
		
		
		Course c=new Course("marths","Physys","chemistry");
		Student s1 = new Student(1,"Rahul",c);
		Student s2 =(Student) s1.clone();
		System.out.println("s1="+s1);
		System.out.println("s2= "+s2);
		s1.course.s1="history";
		System.out.println(s2.course.s1);
//		
//		Student s2 =(Student) s1.clone();
//		System.out.println(s2);
}
}
