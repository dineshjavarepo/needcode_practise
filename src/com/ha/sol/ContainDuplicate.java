package com.ha.sol;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ContainDuplicate {
	
   public static boolean hasDuplicate(int[] nums) {
	   
	   Set<Integer> set = new HashSet<>();
	   
	   List<Integer> isDuplicate = Arrays.stream(nums)
			                                .boxed()
			                                   .filter(num->!set.add(num))
			                                      .toList();
	   
	   return !isDuplicate.isEmpty();
        
    }

}
