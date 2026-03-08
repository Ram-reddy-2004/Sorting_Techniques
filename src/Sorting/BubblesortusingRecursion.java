package Sorting;
import java.util.*;
public class BubblesortusingRecursion {
	static void bubblesort(int[] array,int n) {
		if(n == 1) return;
		for(int i=0;i<n-1;i++) {
			if(array[i+1] < array[i]) {
				int temp=array[i+1];
				array[i+1]=array[i];
				array[i]=temp;
			}
		}
		bubblesort(array,n-1);
	}
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int n=s.nextInt();
		s.nextLine();
		int[] array=Arrays.stream(s.nextLine().split(" ")).mapToInt(Integer::parseInt).toArray();
		bubblesort(array,n);
		for(int i: array) System.out.print(i+" ");

	}

}
