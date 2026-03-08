package Sorting;
import java.util.*;
public class Quicksort {
	public static void main(String[] args) {
		Quick q = new Quick();
		Scanner s = new Scanner(System.in);
		System.out.print("Enter N : ");
		int n= s.nextInt();
		s.nextLine();
		int[] array=Arrays.stream(s.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		q.quicksort(array,0,array.length-1);
		for(int i: array) System.out.print(i + " ");
	}
}
class Quick{
	void quicksort(int[] array,int low,int high) {
		if(low < high) {
			int pIndex=partition(array,low,high);
			quicksort(array,low,pIndex-1);
			quicksort(array,pIndex+1,high);
		}
	}
	int partition(int[] array,int low,int high) {
		int pivot=array[low];
		int i=low,j=high;
		while(i < j) {
			while(array[i] <= pivot && i <= high-1) {
				i++;
			}
			while(array[j] > pivot && j >= low+1){
				j--;
			}
			if(i < j ) {
				int temp=array[i];
				array[i]=array[j];
				array[j]=temp;
			}
		}
		array[low]=array[j];
		array[j]=pivot;
		return j;
	}
}
