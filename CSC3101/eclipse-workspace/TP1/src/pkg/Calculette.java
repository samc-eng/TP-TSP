package pkg;

public class Calculette {

	public static void main(String[] args) {
		int[] tab= new int[args.length];
		int sum=0;
		for (int i=0; i<tab.length; i++) {
			tab[i]=Integer.parseInt(args[i]);
			sum=sum+tab[i];
			System.out.println(tab[i]);
		}
		System.out.println(sum);
	}

}
