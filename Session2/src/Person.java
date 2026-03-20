
public class Person {

	private String firstname;
	private String lastname;
	private int age;
	   
    public Person () {
    	
    }
	
    
    
    
    public Person (String firstname, String lastname, int age) {
    	this.firstname=firstname;
    	this.lastname=lastname;
    	this.age=age;
    	
    }
    
    public void display() {
    	
    	System.out.println("Fname="+firstname+" lname ="+lastname+"age = "+age);
    }
    
}
