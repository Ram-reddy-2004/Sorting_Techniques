package Sorting;

import java.util.Arrays;
import java.util.Scanner;

public class Insertion_using_for {
	static void insertionsort(int[] array,int n) {
		for(int i=1;i<n;i++) {
			for(int j=i;j>0 && array[j-1] > array[j];j--) {
				int temp=array[j-1];
				array[j-1]=array[j];
				array[j]=temp;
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
		insertionsort(array,n);

	}

}
