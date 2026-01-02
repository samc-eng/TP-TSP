package tsp.gps;

public class Location {
	private double longitude;
	private double latitude;
	
	public Location(double lat, double longi) {
		longitude=longi;
		latitude=lat;
	}
	
	public String toString() {
		return "lat : " + this.latitude + " , long : "
				+ this.longitude;
	}

}
