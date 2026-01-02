package tsp.gps;

public class CityId {
	private String name;
	
	public CityId(String name) {
		this.name=name;
	}
	
	
	@Override
	public String toString() {
		return "City : " + this.name;
	}
	
	@Override
	public boolean equals(Object o) {
		if (o instanceof CityId) {
			CityId cityo = (CityId)o;
			if (this.name.equals(cityo.name)) {
				return true;
			}
		}
		return false;
	}
	
	@Override
	public int hashCode(){
		return this.name.hashCode();
	}
}
