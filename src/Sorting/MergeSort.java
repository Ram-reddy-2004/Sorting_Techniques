package Sorting;
import java.util.*;
public class MergeSort {
	static void mergesort(int[] arr , int low, int high) {
		if(low == high) return ;
		int mid = (low+high) / 2 ;
		
		mergesort(arr,0,mid);
		mergesort(arr,mid+1,high);
		merge(arr,low,mid,high);
	}
	static void merge(int[] arr, int low,int mid, int high) {
		int left =low;
		int right = mid+1;
		int k=0;
		int[] temp = new int[(high-low)+1];
		while(left<=mid && right<=high) {
			if(arr[left] < arr[right]) {
				temp[k++]= arr[left];
				left++;
			}else {
				temp[k++]=arr[right];
				right++;
			}
		}
		while(left<=mid) {
			temp[k++]=arr[left];
			left++;
		}
		while(right<=high) {
			temp[k++] = arr[right];
			right++;
		}
		System.out.println("Temp Array : "+Arrays.toString(temp));
		for(int i=0;i<temp.length;i++) {
			arr[i+low]=temp[i];
		}
	}
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		String[] n = s.nextLine().trim().split(" ");
		int[] arr = new int[n.length];
		for(int i=0;i<n.length;i++) {
			arr[i] = Integer.parseInt(n[i]);
		}
		 System.out.println("Before sorting");
		 System.out.println(Arrays.toString(arr));
		 mergesort(arr,0,n.length-1);
		 System.out.println("after sorting");
		 System.out.println(Arrays.toString(arr));
	}

}
