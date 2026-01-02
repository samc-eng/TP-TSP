package pkg;

public class Pokedex {
	public static void main(String[] args) {	
		
		Army test=Army.create();
		for (int i=0; i<8; i++) {
			Army.addMonster(test,Monster.create("Pikachu"+ i, 10));
		}
		
		Army.display(test);
	}
	
}
