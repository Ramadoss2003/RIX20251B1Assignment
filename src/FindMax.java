import java.util.*;
public class FindMax {
	public static void main(String[] args) {
		int a[]= {5,38,9,5,66,1,88};
		
		int max=a[0];
		for (int i = 0; i < a.length; i++) {
			for (int j = i+1; j < a.length; j++) {
				if(max < a[j]) {
					max=a[j];
				}
			}
		}
		System.out.println("Maximum value is :"+max);
	}
}
