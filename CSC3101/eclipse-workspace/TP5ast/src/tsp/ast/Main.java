package tsp.ast;

public class Main {

	public static void main(String[] args) {
		Scalar e1 = new Scalar(1);
		Scalar e2 = new Scalar(2);
		Scalar e3 = new Scalar(3);
		Scalar e4 = new Scalar(4);
		
		Add somme1 = new Add();
		Add somme2 = new Add();
		
		Add somme = new Add();
		
		System.out.println(somme.toString());
		System.out.println(somme.execute());

	}

}
