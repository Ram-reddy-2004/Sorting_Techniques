package Sorting;
import java.util.*;
public class SelectionSort {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n=s.nextInt();
		int[] arr= new int[n];
		for(int i=0;i<n;i++) arr[i]=s.nextInt();
		selectionsort(arr,n);
		for(int i=0;i<n;i++) System.out.print(arr[i]+" ");

	}
	public static int[] selectionsort(int[] arr,int n) {
		for(int i=0;i<n;i++) {
			int minidx=i;
			for(int j=i+1;j<n;j++) {
				if(arr[j] < arr[minidx]) {
					minidx=j;
				}
			}
			int temp=arr[minidx];
			arr[minidx]=arr[i];
			arr[i]=temp;
		}
		return arr;
	}
}
