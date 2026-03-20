
public class Addition {
	
	public float add (float a, int b) {
		return(a+b);
		
	}

	
	public int add (int b, int... a) {
		int sum=0;
		int length =a.length;
		System.out.println("length="+length);
		for (int i = 0; i <length; i++) {
			sum =sum+a[i];
		}
		return sum;
	}
	  
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Addition a=new Addition();
		
		System.out.println("sum ="+a.add(1,2,3,4,5,6,7));
	}

}
