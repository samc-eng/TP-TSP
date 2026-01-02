package pkg;

public class Army {
	Monster[] monsters;
	int top;
	Node first=null;
	
	public static Army create() {
		Army armee= new Army();
		
		Monster[] tab= new Monster[4];
		armee.monsters=tab;
		armee.top=0;
		
		return armee;
	}
	
	public static void addMonster(Army armee, Monster monstre) {
		if (armee.top>=armee.monsters.length) {
			Monster[] tab = new Monster[armee.monsters.length*2];
			for (int i=0; i<armee.top;i++) {
				tab[i]=armee.monsters[i];
			}
			armee.monsters=tab;
			armee.monsters[armee.top]=monstre;
			armee.top++;
			
		} else {
			armee.monsters[armee.top]=monstre;
			armee.top++;
		}
		
		armee.first=Node.create(monstre, armee.first);
	}
	
	public static void display(Army armee) {
		Node cur=armee.first;
		for (int i=0; i<armee.top; i++) {
			Monster.display(armee.monsters[i]);
		}
		
		while (cur != null) {
			Monster.display(cur.monster);
			cur = cur.next;
		}
	}
}
