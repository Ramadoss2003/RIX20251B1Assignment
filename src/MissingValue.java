
public class MissingValue {

	public static void main(String[] args) {
		int []a= {1,5,2,4};
		
		int k=1;
		for (int i = 0; i < a.length; i++) {
			if(k!=a[i]) {
				continue;
			}else
				k++;
		}
		System.out.println("Missing value is :"+k);
	}
}
