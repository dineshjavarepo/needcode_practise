package com.ha.sol;

import java.util.Map;
import java.util.stream.Collectors;

public class ValidAnagram {
	
	public static boolean isAnagram(String s, String t) {

		if(s.length()!=t.length())
			return false;
		
		Map<Character, Long> map1 = s.chars()
				                       .mapToObj(c->(char)c)
				                         .collect(Collectors.groupingBy(c->c,Collectors.counting()));
		
		Map<Character, Long> map2 = t.chars()
				                        .mapToObj(c->(char)c)
				                            .collect(Collectors.groupingBy(c->c,Collectors.counting()));
		
		return map1.equals(map2);
    }

}
