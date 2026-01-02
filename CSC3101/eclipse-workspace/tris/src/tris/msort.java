package tris;
import java.util.Random;

public class msort {

	public static void main(String[] args) {
		int[] tab = {4,7,3,9,1,2,5};
		
		display(mergeSort(tab));
		evaluatePerformance(50,15);
	}
	
	static void display(int[] tab) {
		for(int i=0; i<tab.length;i++) {
			System.out.println(tab[i]);
		}
	}
	
	static int[] right(int[] tab) {
		int[] test= new int[tab.length-1];
		for(int i=0; i<test.length; i++) {
			test[i]=tab[i+1];
		}
		return test;
	}
	
	static int[] merge(int val, int[] tab) {
		int[] test= new int[tab.length+1];
		test[0]=val;
		for(int i=1; i<test.length; i++) {
			test[i]=tab[i-1];
		}
		return test;
	}
	
	static int[] merge(int[] t1, int[] t2) {
		if (t1.length==0) {
			return t2;
		} else if (t2.length==0) {
			return t1;
		} else if (t1[0]<=t2[0]) {
			return merge(t1[0],merge(right(t1), t2));
		} else {
			return merge(t2[0],merge(right(t2), t1));
		}
	}
	
	/*Le partionnement*/
	static int[] extract(int[] tab, int start, int end) {
		int[] res= new int[end-start];
		for(int i=0; i<res.length; i++) {
			res[i]=tab[start+i];
		}
		return res;
	}
	
	/*Tri fusion*/
	static int[] mergeSort(int[] tab) {
		if (tab.length<=1) {
			return tab;
		}else {
			return merge(mergeSort(extract(tab,0,tab.length/2)),
					mergeSort(extract(tab,tab.length/2,tab.length)));
		}
	}
	
	static void evaluatePerformance(int nElements, int nExperiments) {
		long time=0;
		Random rand= new Random();
		
		for(int i=0; i<nExperiments;i++) {
			int[] test=new int[nElements];
			for(int j=0; j<test.length;j++) {
				test[j]=rand.nextInt();
			}
			long t0=System.nanoTime();
			mergeSort(test);
			long t1=System.nanoTime();
			time+=(t1-t0);
		}
		
		System.out.println(time/nExperiments);
		
	}
}
