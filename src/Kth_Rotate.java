import java.util.*;

public class Kth_Rotate {
	static Scanner sc= new Scanner(System.in);
	public static void main(String[] args) {
		int a[] = {3,8,9,7,6};
		
		System.out.print("Enter kth value :");
		int k=sc.nextInt();
		
		while(k>0) {
			int first = a[0];
		for(int i=0; i<a.length-1; i++) {
			a[i]=a[i+1];
		}
		a[a.length-1]=first;
		k--;
	}
		System.out.println(Arrays.toString(a));
	}
}
