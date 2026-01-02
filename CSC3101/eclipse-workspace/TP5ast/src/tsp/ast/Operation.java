package tsp.ast;

abstract class Operation implements Node {
	private Node[] ops;
	
	public Node op(int i) {
		return ops[i];
	}
	
	abstract String opString();
	
	public int nbOps() {
		return this.ops.length;
	}
	
	public Operation( Node... ops) {
		this.ops=ops;
	}
	
	@Override
	public String toString() {
		String res = "(" + this.opString() + op(nbOps()-2).toString() + " " + 
				op(nbOps()-2).toString() + ")";
		
		for(int i=this.nbOps()-3; 0; i-- ) {
			res = "(" + this.opString() + op(i) + res;
		}
		
		return res;
	}
}
