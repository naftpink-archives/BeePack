package beepack.servers;

public class ServersXD {

	private String serverip;
	private String owner;
	
	public ServersXD(String serverip, String owner) {
		this.serverip = serverip;
		this.owner = owner;
	}
	
	public String getServerIp() {
		return serverip;
	}
	public String getOwner() {
		return owner;
	}
}
