package tris;

import java.util.Random;

public class BubbleSort {

	public static void main(String[] args) {
		double[] tab =  { 2.3, 17.0, 3.14, 8.83, 7.26 } ;
		
		for (int i=0; i<tab.length; i++) {
			System.out.println(tab[i]);
		}
		
		sort(tab);
		for (int i=0; i<tab.length; i++) {
			System.out.println(tab[i]);
		}
		
		evaluatePerformance(50,15);
	}

	static void swap(double[] tab, int i, int j) {
		double inter = tab[i];
		tab[i]=tab[j];
		tab[j]=inter;
	}
	
	static void sort(double[] tab) {
		for (int i=tab.length-1; i>0; i--) {
			for (int j=0; j < i; j++) {
				if (tab[j]>tab[j+1]) {
					swap(tab,j,j+1);
				}
			}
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
