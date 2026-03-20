
public class Parent {

  private int no;
  public Parent() {
	  System.out.println("default");
	  no=100;
	  
  }
  
  public Parent(int no) {
	  System.out.println("Constructor of parent ");
	  this.no=no;
	  
  }
  
  
  
  public int getNo() {
	  return no;
  }
	

}
