package beepack.updater;

public class UpdaterUpdater {

	private Integer oldversion;
	private Integer newversion;
	
	public UpdaterUpdater(Integer oldversion, Integer newversion) {
		this.oldversion = oldversion;
		this.newversion = newversion;
	}
	
	public Integer getOldVersion() {
		return oldversion;
	}
	public Integer getNewVersion() {
		return newversion;
	}
	
}
