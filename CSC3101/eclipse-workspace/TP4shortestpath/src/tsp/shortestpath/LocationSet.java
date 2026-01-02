package tsp.shortestpath;

public class LocationSet {
	private Location[] locations;
	private int nbLocations;
	
	public LocationSet() {
		this.nbLocations=0;
		this.locations=new Location[4];
	}
	
	public void add(Location location) {
		if (this.nbLocations==this.locations.length) {
			Location[] tab= new Location[this.locations.length*2];

			for (int i=0; i<nbLocations; i++) {
				tab[i]=this.locations[i];
			}
			this.locations=tab;			
		}
		this.locations[this.nbLocations]=location;
		this.nbLocations++;
	}
	
	public Location removeMin() {
		if (this.nbLocations==0) {
			return null;
		} else {
			double mini = this.locations[0].getDistance();
			int ind=0;
			
			for (int i=1; i<this.nbLocations;i++) {
				if (mini>this.locations[i].getDistance()){
					mini=this.locations[i].getDistance();
					ind=i;
				}
			}
			Location locMin=this.locations[ind];
			
			this.locations[ind]=this.locations[this.nbLocations-1];
			nbLocations--;
			
			return locMin;
		}
		
		
	}
}
