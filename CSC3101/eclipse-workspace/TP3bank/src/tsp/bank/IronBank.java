package tsp.bank;

public class IronBank {

	public static void main(String[] args) {
		Bank test = Bank.create();
		
		test.lookupOrCreate("Tyrion");
		test.lookupOrCreate("Jaime");
		test.lookupOrCreate("Cersei");
		test.lookupOrCreate("Tywin");
		test.lookupOrCreate("Kevan");
		test.lookupOrCreate("Lancel");
		test.lookupOrCreate("Alton");
		test.lookupOrCreate("Martyn");
		test.lookupOrCreate("Willem");
		
		
	}

}
