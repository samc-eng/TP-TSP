package tris;
import java.util.Random;

public class InsertionSort {
	public static void main(String[] args) {
		double[] tab = new double[args.length];
		
		for (int i=0; i<args.length; i++) {
			tab[i]=Double.parseDouble(args[i]);
		}
		
		double[] test=sort(tab);
		
		for (int i=0; i<args.length; i++) {
			System.out.println(test[i]);
		}
		
		evaluatePerformance(50,50);
	}
	
	static double[] sort(double[] tab) {
		double[] sorted = new double[tab.length];
		for (int i=0; i<tab.length; i++) {
			int indDecalage=findInsertion(sorted, tab[i],i);
			shift(sorted, indDecalage, i);
			sorted[indDecalage]=tab[i];
		}
		
		return sorted;
	}
	
	static int findInsertion(double[] tab, double elem, int ind) {
		int res=ind;
		while (res>0 && elem<tab[res-1]) {
			res--;
		}
		return res;
	}
	
	static void shift(double[] tab, int indDecalage, int index) {
		for (int i=index; i>indDecalage;i--) {
			tab[i]=tab[i-1];
		}
	}
	
	static void evaluatePerformance(int nElements, int nExperiments) {
		long time=0;
		Random rand= new Random();
		
		for(int i=0; i<nExperiments;i++) {
			double[] test=new double[nElements];
			for(int j=0; j<test.length;j++) {
				test[j]=rand.nextInt();
			}
			long t0=System.nanoTime();
			sort(test);
			long t1=System.nanoTime();
			time+=(t1-t0);
		}
		
		System.out.println(time/nExperiments);		
	}
}
