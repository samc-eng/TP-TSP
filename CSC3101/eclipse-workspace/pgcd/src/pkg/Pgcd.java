package pkg;

public class Pgcd {

	public static void main(String[] args) {
		if ( args.length != 2 ) {
			System.exit(1);
		} else { 
			int p = Integer.parseInt(args[0]);
			int q = Integer.parseInt(args[1]);
			System.out.println(p);
			System.out.println(q);
			
			while (p > 0 & q > 0 ) { 
				if (p>q) {
					p=p-q;
				} else {
					q=q-p;
				}
			}
			
			if ( p<= 0 ) {
				System.out.println(q);
			} else {
				System.out.println(p);
			}
		}

	}

}
