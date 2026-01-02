package tsp.bank;

public class Bank {
	Node root;
	
	static Bank create() {
		Bank res= new Bank();
		res.root=Node.create();
		return res;
	}
	
	Account lookupOrCreate(String name) {
		return this.root.lookupOrCreate(name);
	}
	
	void display() {
		this.root.display();
	}
}
