package tsp.shortestpath;

public class Location {
	private String name;
	private double latitude;
	private double longitude;
	private int R = 6378;
	private Location[] neighbors;
	private double distance;
	private Location from;

	public Location(String name, double latitude, double longitude) {
		this.name=name;
		this.latitude=Math.PI*latitude/180;
		this.longitude=Math.PI*longitude/180;
		this.distance=Double.POSITIVE_INFINITY;
	}
	
	public void display() {
		System.out.println(this.name);
		System.out.println(this.latitude);
		System.out.println(this.longitude);
	}
	
	public double distanceTo(Location to) {
		return R * (Math.PI/2 - Math.asin(Math.sin(to.latitude) 
				* Math.sin(this.latitude) 
				+ Math.cos(to.longitude - this.longitude) 
				* Math.cos(to.latitude) * Math.cos(this.latitude)));
	}
	
	public void setNeighbors(Location... neighbors) {
		this.neighbors = neighbors;
	}
	
	public double getDistance() {
		return this.distance;
	}
	
	public void proceedNode(LocationSet set) {
		
		for (int i=0; i<this.neighbors.length ; i++) {
			if (this.neighbors[i].distance==Double.POSITIVE_INFINITY) {
				set.add(this.neighbors[i]);
			}
			
			double next=this.distance+
					this.distanceTo(this.neighbors[i]);
			
			if (next<this.neighbors[i].distance) {
				this.neighbors[i].distance=next;
				this.neighbors[i].from=this;
			}
			
		}
	}
	
	public void reinit() {
		if (this.distance!=Double.POSITIVE_INFINITY) {
			this.distance=Double.POSITIVE_INFINITY;
			
			for(int i=0;i<this.neighbors.length;i++) {
				this.neighbors[i].reinit();
			}
		}
	}
	
	
	public void findPathTo(Location to) {
		this.distance=0;
		LocationSet set= new LocationSet();
		Location cur=this;
		
		while (cur!=null && cur!=to) {
			cur.proceedNode(set);
			cur=set.removeMin();
		}
		
		if (cur == null) {
			System.out.println("Il n'y a pas de chemin vers cette ville");
		} else {
			System.out.println("Votre voyage de " + this.name + " à " + to.name);
			for (cur=to; cur!=this ;cur=cur.from) {
				System.out.println(cur.name + " à " + cur.distance);
			}
		}
		
		this.reinit();
	}
}
