import java.util.Stack;

public class Practice {

	public static void main(String[] args) {
		int[] a = { 4, 3, 1, 2, 5 };
		int[] b = { 0, 1, 0, 0, 0 };

		Stack<Integer> stack1 = new Stack<Integer>();
		Stack<Integer> stack2 = new Stack<Integer>();

		for (int i = 0; i < a.length; i++) {
			int fish = a[0];
			for (int j = 0; j < b.length; j++) {
				if (b[j] == 0) {
					stack1.push(fish);
					break;
				}
			}
		}
		System.out.println(stack1);
		System.out.println(stack2);
	}
}
