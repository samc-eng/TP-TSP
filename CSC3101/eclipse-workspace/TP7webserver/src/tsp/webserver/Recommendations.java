package tsp.webserver;

import java.util.Collection;
import java.util.ArrayList;

public class Recommendations {
	private Collection<String> recommendations;
	
	public Recommendations() {
		Collection<String> tab = new ArrayList<>();
		this.recommendations=tab;
	}
	
	public void addRecommendation(String recommendation) {
		this.recommendations.add(recommendation);
	}
	
	@Override
	public String toString() {
		String res="";
		for (String chaine:this.recommendations) {
			res= res + chaine + System.lineSeparator();
		}
		return res;
	}
}
