
public class WrapperDemo {

	
	public static void main(String[] args) {
		int no=100;
		Integer i =new Integer(no);
		String str="30";
		int b =Integer.parseInt(str);
		Integer c = Integer.valueOf(str);
		
		int t =20;
		Integer s =t;
		int y=s;
		System.out.println(s);
		
	}
}
