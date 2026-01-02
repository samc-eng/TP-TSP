package tsp.bank;

public class Account {
	String name;
	double balance;
	
	static Account create(String nom) {
		Account res= new Account();
		res.name=nom;
		res.balance=Math.floor(Math.random()*100);
		
		return res;
	}
	
	void display() {
		System.out.println(this.name + ": € " + this.balance);
	}
	
	int compareTo(String name) {
		return this.name.compareTo(name);
	}
}
