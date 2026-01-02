package tsp.bank;

public class Node {
	Account value;
	Node fg;
	Node fd;
	
	static Node create() {
		Node res= new Node();
		return res;
	}
	
	Account lookupOrCreate(String name) {		
		if (this.value==null) {
			Node res = create();
			res.value =Account.create(name);
			res.fd=create();
			res.fg=create();
			
			return res.value;
		} else {
			if (this.value.name.compareTo(name)<0) {
				return this.fg.lookupOrCreate(name);
			} else {
				return this.fd.lookupOrCreate(name);
			}
		}
	}
	
	void display() {
		this.value.display();
	}
}
