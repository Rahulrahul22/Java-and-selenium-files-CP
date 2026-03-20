
public class Child extends Parent {
	
	
	private int no;
	
	public Child() {
//		super();
System.out.println("deafault of child");
	
	}
	
	public Child (int no) {
		super(100);
		System.out.println("constructor of child");
		this.no=no;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//       Child c= new Child();
//       System.out.println(c.no);
//       System.out.println("no= "+c.getNo());
       Child c=new Child(10);
	}

}
