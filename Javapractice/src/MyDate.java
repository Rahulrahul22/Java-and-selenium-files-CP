import java.util.Scanner;

public class MyDate {
	private int dd, mm,yy;
	
	public void setDd(int d)
	{
		dd=d;
	}
	
	public int getDd() {
		return dd;
		
	}
	
	

	public static void main(String[] args) {
		System.out.println("enter number");
		
	Scanner s = new Scanner(System.in);
	int day=s.nextInt();
		
		// TODO Auto-generated method stub
  MyDate d=new MyDate();
  d.setDd(day);
  int v= d.getDd();
   System.out.println(v);
	}

}
