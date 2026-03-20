
public class EnumDemo1 {

	
	
	
	enum Coffee{
		small(45), medium(60),large(90);
		
		private int price;
		private Coffee (int price) {
			this.price =price;
			
		}
		public int getPrice() {
			return price;
		}
		
	}
	
	public static void main(String[] args) {
		Coffee c = Coffee.small;
		System.out.println(c+" Coffe price Rs:"+c.getPrice());
	}
	
}
