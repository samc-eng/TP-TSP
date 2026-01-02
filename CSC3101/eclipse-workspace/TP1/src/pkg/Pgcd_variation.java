package pkg;

public class Pgcd_variation {

	public static void main(String[] args) {
		int p = Integer.parseInt(args[0]);
		int q = Integer.parseInt(args[1]);
		
		while (p > 0 & q > 0 ) { 
			if (p>=q) {
				int inter=p;
				p=q;
				q=inter%q;
			} else {
				int inter=q;
				q=p;
				p=inter%p;
			}
		}
		
		if ( p<= 0 ) {
			System.out.println(q);
		} else {
			System.out.println(p);
		}

	}

}
