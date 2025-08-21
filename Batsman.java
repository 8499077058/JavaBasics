package inheritance;

public class Batsman extends Player {
	private int centuries;		//	45
	private int  halfcenturies;	//	65
	private int  runsScored;	//	10000
	private int  sixes;			// 74
	private int  fours;			//	89
	private int  no_of_outs;	//	14
	private int  ballsFaced;	//11000
	public Batsman() {}
	
	//					41,			"Virat",		"MP",			45,				65,				10000,		74,		   89,		14,					11000)
	public Batsman(int jerseyNo,String name,String address, int centuries,int halfCenturies,int runsScored,int sixes,int fours,int no_of_outs, int ballsFaced) {
		super(jerseyNo,name,address);
		setJerseyNo(jerseyNo); // setjerseyNo(41)
		setName(name);			// setname(Virat)
		setAddress(address);	// setAddress(MP)
		
		this.centuries = centuries;
		this.halfcenturies = halfCenturies;
		this.runsScored = runsScored;
		this.sixes = sixes;
		this.fours = fours;
		this.no_of_outs = no_of_outs;
		this.ballsFaced = ballsFaced;
		
	}

	public int getCenturies() {
		return centuries;
	}

	public void setCenturies(int centuries) {
		this.centuries = centuries;
	}

	public int getHalfcenturies() {
		return halfcenturies;
	}

	public void setHalfcenturies(int halfcenturies) {
		this.halfcenturies = halfcenturies;
	}

	public int getRunsScored() {
		return runsScored;
	}

	public void setRunsScored(int runsScored) {
		this.runsScored = runsScored;
	}

	public int getSixes() {
		return sixes;
	}

	public void setSixes(int sixes) {
		this.sixes = sixes;
	}

	public int getFours() {
		return fours;
	}

	public void setFours(int fours) {
		this.fours = fours;
	}

	public int getNo_of_outs() {
		return no_of_outs;
	}

	public void setNo_of_outs(int no_of_outs) {
		this.no_of_outs = no_of_outs;
	}

	public int getBallsFaced() {
		return ballsFaced;
	}

	public void setBallsFaced(int ballsFaced) {
		this.ballsFaced = ballsFaced;
	}
	
	
	@Override
	public String toString() {
		return "Batsman[ " + super.toString()+ "centuries=" + centuries + ", halfcenturies=" + halfcenturies + ", runsScored=" + runsScored
				+ ", sixes=" + sixes + ", fours=" + fours + ", no_of_outs=" + no_of_outs + ", ballsFaced=" + ballsFaced + "]"
		;
	}

	
	

}
