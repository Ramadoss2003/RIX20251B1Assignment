import java.util.Arrays;

public class MergeSort {
	public static void main(String[] args) {
		int[] a = { 2, 4, 3, 1, 5 };

		divid(a, 0, a.length - 1);
		System.out.println(Arrays.toString(a));
	}

	public static void divid(int[] a, int l, int h) {
		if (l >= h) {
			return;
		}
		int mid = (l + h) / 2;

// divid left 
		divid(a, l, mid);
// divid right
		divid(a, mid + 1, h);
// merge 
		merge(a, l, mid, h);
	}

	public static void merge(int[] a, int l, int mid, int h) {
		int left = l, right = mid + 1;
		int[] k = new int[h-l+1];
		int x = 0;

		while (left <= mid && right <= h) {
			if (a[left] <= a[right])
				k[x++] = a[left++];
			else
				k[x++] = a[right++];
		}

		while (left <= mid) {
			k[x++] = a[left++];
		}

		while (right <= h) {
			k[x++] = a[right++];
		}
		x = 0;

		for (int i = l; i <= h; i++) {
			a[i] = k[x++];
		}
	}
}
