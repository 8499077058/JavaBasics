package inheritance;

public class Bowler extends Player {

private int wicketsTaken,ballBowled;
	
	
	public Bowler() {}
	
	public Bowler(int jerseyNo,String name,String address,int  wicketsTaken,int ballBowled) {
		setJerseyNo(jerseyNo);
		setName(name);
		setAddress(address);
		
		this.wicketsTaken = wicketsTaken;
		this.ballBowled = ballBowled;
	}

	@Override
	public String toString() {
		return "Bowler[ " + super.toString() + " wicketsTaken=" + wicketsTaken +
				", ballBowled=" + ballBowled + "]";
	}
}
