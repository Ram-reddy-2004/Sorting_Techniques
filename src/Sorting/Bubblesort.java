package Sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Bubblesort {
	static void bubblesort(int[] array,int n) {
		for(int i=0;i<n-1;i++) {
			int didswap=0;
			for(int j=0;j<n-i-1;j++) {
				if(array[j+1] < array[j]) {
					int temp=array[j+1];
					array[j+1]=array[j];
					array[j]=temp;
					didswap=1;
				}
				if(didswap ==0) break;
			}
		
		}
		System.out.println(Arrays.toString(array));
	}

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.print(" N : ");
		int n =s.nextInt();
		int[] array=new int[n];
		for(int i=0;i<n;i++) {
			array[i]= s.nextInt();
		}
		bubblesort(array,n);
	}

}
