import java.util.*;

public class ReverseArray_1 {

	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int a[] = { 1, 2, 3,4,7,8,3,0 };

		int l = 0, r = a.length - 1;

		while (l < r) {
			int temp = a[l];
			a[l] = a[r];
			a[r] = temp;
			l++;
			r--;
		}
		System.out.println(Arrays.toString(a));
	}

	public static void reverse(int[] a) {
		ArrayList<Integer> list = new ArrayList<Integer>();

		for (int i = 0; i < a.length; i++) {
			list.add(a[i]);
		}
		System.out.println(list.reversed());
	}
}
