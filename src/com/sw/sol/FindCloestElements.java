package com.sw.sol;

import java.util.*;

public class FindCloestElements {
	
	public List<Integer> findClosestElements(int[] arr, int k, int x) {
		
		int bestStart = 0;

        // Compare every window of size k
        for (int start = 1; start <= arr.length - k; start++) {

            // Previous window starts at bestStart
            // Current window starts at start

            int prevLeft = arr[bestStart];
            int currRight = arr[start + k - 1];

            // If the new window is better, update bestStart
            if (Math.abs(currRight - x) < Math.abs(prevLeft - x)) {
                bestStart = start;
            }
        }

        List<Integer> result = new ArrayList<>();

        for (int i = bestStart; i < bestStart + k; i++) {
            result.add(arr[i]);
        }

        return result;
	}

}
