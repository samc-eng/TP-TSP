package tsp.webserver;


public class Film {
	private String title;
	private int year;
	
	public Film(String title, int year) {
		this.title=title;
		this.year=year;
	}

	@Override
	public String toString() {
		return "Film [title=" + title + ", year=" + year + "]";
	}
	
	@Override
	public boolean equals(Object o) {
		if (o instanceof Film) {
			Film filmo=(Film)o;
			if (filmo.title.equals(this.title) && filmo.year==this.year) {
				return true;
			}
		}
		return false;
	}
	
	@Override
	public int hashCode() {
		return this.title.hashCode()+this.year;
	}
}
