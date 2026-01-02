package tsp.webserver;

import java.util.Map;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

public class FilmDB {
	private Map<Film,Recommendations> tab;
	
	public FilmDB() {
		this.tab=new HashMap<>();
	}
	
	public void create(String title, int year) throws FilmAlreadyExistsException{
		Film film=new Film(title, year);
		if (tab.get(film)!=null) {
			throw new FilmAlreadyExistsException(film + " existe déjà");
		} else {
			Recommendations rec=new Recommendations();
			this.tab.put(film,rec);
		}
	}
	
	@Override
	public String toString() {
		String res="";
		Collection<Film> test= tab.keySet();
		Iterator<Film> it = test.iterator();
		while (it.hasNext()) {
			Film film= it.next();
			res=res+film+System.lineSeparator();
		}
		return res;
	}
	
	public Recommendations lookup(String title, int year) throws FilmDoesNotExistsException {
		Film film = new Film(title, year);
		if (tab.get(film)==null) {
			throw new FilmDoesNotExistsException(film + " n'existe pas");
		} else {
			return tab.get(film);
		}
	}
}
