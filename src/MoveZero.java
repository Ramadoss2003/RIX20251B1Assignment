import java.util.Arrays;

public class MoveZero {

	public static void main(String[] args) {
		int a[]= {0,1,0,3,12};
		
		int index=0;
		
		for (int i = 0; i < a.length; i++) {
			if(a[i]!=0) {
				a[index++]=a[i];
			}
		}
		while(index < a.length) {
			a[index++]=0;
		}
		int res[] = new int[a.length];
		for(int i=0; i<a.length; i++) {
			res[i]=a[i];
		}
		System.out.println(Arrays.toString(res));
	}
}
