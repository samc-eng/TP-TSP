package pkg;

public class Node {
	Monster monster;
	Node next;
	
	public static Node create(Monster monstre, Node suivant) {
		Node futur= new Node();
		futur.monster=monstre;
		futur.next=suivant;
		return futur;
	}
}
