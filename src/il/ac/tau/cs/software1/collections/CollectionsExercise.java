package il.ac.tau.cs.software1.collections;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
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
	 
	 Map<Character, Map<String, Integer>> counterMap = new HashMap<>();
	 Map<Character, Integer> map = new HashMap<>();

	 for (Map<Character, Set<String>> dic : mapsList) {
		// for each dictionary
		 for (Map.Entry<Character, Set<String>> entry : dic.entrySet()) {
			// for each mini map
       		 Character character = entry.getKey();

      		  Map<String, Integer> counts = counterMap.computeIfAbsent(character, key -> new HashMap<>());

      	 	 for (String value : entry.getValue()) {
				if (value ==null){
					counts.put(value, 0);
				}
				else{
            	counts.put(value, counts.getOrDefault(value, 0) + 1);}
        		}
   		 }
			
	}
		for (Map.Entry<Character, Map<String, Integer>> entry: counterMap.entrySet()) {
   			 int maxCount = 0;
   			 for (int count : entry.getValue().values()) {
     			   maxCount = Math.max(maxCount, count);
   			 }
    		map.put(entry.getKey(), maxCount);
		}

	
	 return map;

	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p)  { // Question 15
		Comparator <Integer> comp = new Comparator<Integer>() {
                    @Override
                    public int compare(Integer o1, Integer o2) {
                        double cos1 = Math.cos(o1 % p);
						double cos2 = Math.cos(o2 % p);
						if ( cos1< cos2){
							return -1;
						}
						else if (cos1 == cos2){
							return 0;
						}
						
						return 1;
                    }
			
		};
		List<Integer> lstCopy = new ArrayList<>();
		for (int elem : lst) {
			lstCopy.add(elem);
		}
		Collections.sort(lstCopy, comp);

		return lstCopy;
		
	}

   
}
