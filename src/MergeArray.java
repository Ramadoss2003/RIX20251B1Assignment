import java.util.*;
public class MergeArray {
	
	public static void main(String[] args) {
//		HashSet bag1 = new HashSet();
//		bag1.add(1);
//		bag1.add(2);
//		bag1.add(2);
//		bag1.add(3);
//		bag1.add(4);
//		
//		HashSet bag2 = new HashSet();
//		bag2.add(3);
//		bag2.add(4);
//		bag2.add(5);
//		bag2.add(6);
//		bag2.add(7);
//		
//		HashSet res = new HashSet();
//		for(Object i : bag1) {
//			res.add(i);
//		}
//		for(Object j : bag2) {
//			res.add(j);
//		}
//		System.out.println(res);
		
		ArrayList bag1= new ArrayList();
		bag1.add(1);
		bag1.add(2);
		bag1.add(2);
		bag1.add(3);
		bag1.add(4);
		
		ArrayList bag2= new ArrayList();
		bag2.add(3);
		bag2.add(4);
		bag2.add(5);
		bag2.add(6);
		bag2.add(7);
		
		ArrayList res = new ArrayList();
		
		bag1.addAll(bag2);
		
		for(Object obj : bag1) {
			if(!res.contains(obj)) {
				res.add(obj);
			}
		}
		System.out.println(res);
	}
}
