package Sorting;
import java.util.*;
public class insertionsort_using_recursion {

	public static void main(String[] args) {
		Scanner  s = new Scanner(System.in);
		int n=s.nextInt();
		int[] arr=new int[n];
		for(int i=0;i<n;i++) arr[i]=s.nextInt();
		insertionsort(arr,1,n);
		
		for(int i : arr) System.out.print(i+" ");

	}
	public static void insertionsort(int[] arr,int i,int n) {
		if(i==n) return ;
		for(int j=i;j >0 && arr[j-1] > arr[j] ;j--) {
			int temp=arr[j-1];
			arr[j-1]=arr[j];
			arr[j]=temp;
		}
		insertionsort(arr,i+1,n);
	}
	

}
