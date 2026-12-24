package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> map = new HashMap <Character, Integer>();
		for (Map<Character, Set<String>> elem : mapsList) {
			Set <Character> keys = elem.keySet();
			for (char k : keys) {
				if(map.containsKey(k)){
					map.replace(k, map.get(k)+1);
				}
				else{
					map.put(k, 1);
				}
				
			}

		}
		
		return map;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		return null;
	}
}
