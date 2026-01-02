package pkg;

public class Monster {
	String name;
	int health=10; //meurt à 0
	
	public static Monster create(String nom, int sante) {
		Monster test= new Monster();
		
		test.name = nom;
		test.health=sante;
		
		return test;	
	}

	public static void display(Monster monstre) {
		System.out.println("Monster<" + monstre.name + ">");
	}
	
}
