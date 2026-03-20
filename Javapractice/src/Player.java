
public class Player {

	private String PlayerName;
	private String PlayerCountry;
	
	
	
	public Player() {
		System.out.println("default");
		PlayerCountry="India";
	}
	
	public Player(String PlayerName) {
		
		this();
		System.out.println("para");
		this.PlayerName=PlayerName;
	}
	public String toString() {
		return "playerName= "+PlayerName+" , playercountry= "+PlayerCountry;
		
	}
	public static void main(String[] args) {
		Player p = new Player("virat");
		
		System.out.println(p);
	}
}
