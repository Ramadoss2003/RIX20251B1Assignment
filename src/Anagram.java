import java.util.*;

public class Anagram {
	public static void main(String[] args) {
		String []a = {"ate","tea","tan","ate","nat","bat"};
		System.out.println(checkAnagram(a));
	}
	public static List<List<String>> checkAnagram(String []a){
		if(a==null || a.length==0) {
			return new ArrayList<List<String>>();
		}
		
		Map<String, List<String>> map = new HashMap<String, List<String>>();
		
		for (String string : a) {
			char [] ch = string.toCharArray();
			Arrays.sort(ch);
			String str = new String(ch);
			
			if(!map.containsKey(str)) {
				map.put(str, new ArrayList<String>());
			}
			map.get(str).add(string);
		}
		return new ArrayList<List<String>>(map.values());
	}
}
