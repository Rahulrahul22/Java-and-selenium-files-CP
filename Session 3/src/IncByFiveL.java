
public class IncByFiveL {
 
	
	public static void main(String[] args) {
		IncByFiveI i =(a) ->(a+5);
		System.out.println(i.incByFive(5));
		System.out.println(i.incByFive(7));
	}
}
