
public class Person{
	
	private String name;
	private int age=18;
	
	public Person(String name, int age){
		
		this.name=name;
		this.age=age;
		
	}
	 public void display() {
		 System.out.println("Name: "+ name);
		 System.out.println("age: "+ age);
	 }
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Person p1 =new Person("Rahul",23);
       p1.display();
       
	}

}
