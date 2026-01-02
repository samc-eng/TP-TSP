package tsp.ast;

public class Add extends Operation{
	public Add() {
		super();
	}
	
	public String opString() {
		return "+";
	}
	
	@Override
	public int execute(){
		return super.op(0).execute() + super.op(1).execute();
	}
	
}
