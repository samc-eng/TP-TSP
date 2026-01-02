package tsp.ast;

public class Scalar implements Node {
	private int value;
	
	public Scalar(int value){
		this.value=value;
	}
	
	public int get() {
		return this.value;
	}
	
	@Override
	public String toString() {
		return Integer.toString(this.get());
	}
	
	public int execute() {
		return this.value;
	}
}
