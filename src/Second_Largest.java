import java.util.Arrays;

public class Second_Largest {

	public static void main(String[] args) {
		int a[]= {99,20,4,45,99,100};
		
		for (int i = 0; i < a.length; i++) {
			for (int j = i+1; j < a.length; j++) {
				if(a[i]>a[j]) {
					int temp = a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		System.out.println("Second largest :"+a[a.length-2]);
	}
}
