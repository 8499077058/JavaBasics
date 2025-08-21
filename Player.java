package inheritance;

public class Player {

	private int jerseyNo;		//	41
	//				Virat,MP
	private String name,address;
	
	public Player() {}
	
	public Player(int jerseyNo,String name,String address) {
		this.jerseyNo = jerseyNo;
		this.name = name;
		this.address = address;
	}
	//								41
	public void setJerseyNo(int jerseyNo) {
		this.jerseyNo = jerseyNo;
	}
	//							Virat
	public void setName(String name) {
		this.name = name;
	}
	//								MP
	public void setAddress(String address) {
		this.address = address;
	}
	
	public int getJerseyNo() {
		return jerseyNo;
	}
	public String getName() {
		return name;
	}
	public String getAddress() {
		return address;
	}

	@Override
	public String toString() {
		return "jerseyNo=" + jerseyNo + ", name=" + name + ", address=" + address ;
	}
	
}



