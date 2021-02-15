package beepack.users;

public class BlacklistUser {

	private String name;
	private String admin;
	private String reason;
	
	public BlacklistUser(String name, String admin, String reason) {
		this.name = name;
		this.admin = admin;
		this.reason = reason;
	}
	
	public String getName() {
		return name;
	}
	public String getAdmin() {
		return admin;
	}
	public String getReason() {
		return reason;
	}
	
}
