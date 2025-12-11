import java.util.*;

public class Kth_Largest {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int a[] = { 5, 38, 9, 6, 1, 9, 5, 6 ,5,6};
		System.out.println("Original Array :"+Arrays.toString(a));
		int count = 0;
		for (int i = 0; i < a.length; i++) {
			for (int j = i + 1; j < a.length; j++) {
				if (a[i] == a[j]) {
					a[j] = Integer.MIN_VALUE;
				}
			}
		}
		
		for (int i = 0; i < a.length; i++) {
			if (a[i] == Integer.MIN_VALUE) {
				count++;
			} else {
				continue;
			}
		}
		int[] remdup = new int[a.length - count];

		for (int i = 0; i < remdup.length; i++) {
			if (a[i] != Integer.MIN_VALUE) {
				remdup[i] = a[i];
			}
		}
//		System.out.println("Remove Duplicates :"+Arrays.toString(remdup));
		
		int n = a.length;

		System.out.print("Enter kth value :");
		int k = sc.nextInt();

		Arrays.sort(a);
		System.out.println(k+" largest value is :"+a[n - k]);
	}
}
