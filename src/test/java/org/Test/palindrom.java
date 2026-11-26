package org.Test;

import java.util.LinkedHashMap;
import java.util.Map;

public class palindrom {

	public static void main(String[] args) {
		String s="hello";
//		String r="";
//		for(int i=s.length()-1;i>=0;i--) {
//			r+=s.charAt(i);
//		}
//		
//		if(r.equals(s))
//		{
//			System.out.println(" is palindrome");
//		}
//		else {
//			System.out.println(" is not palindrome");
//		}
//		System.out.println(r);
//		
//		
		
		
		Map<Character,Integer> map= new LinkedHashMap<>();
		for(char c:s.toCharArray()) {
			map.put(c, map.getOrDefault(c, 0)+1);
		}
		System.out.println(map);
	}

}
