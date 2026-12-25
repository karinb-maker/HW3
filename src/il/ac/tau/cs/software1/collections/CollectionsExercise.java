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
		for (Character key : dic.keySet()) {
			Map<String, Integer> tempMap = new HashMap<String,Integer>() ;
			if(dic.get(key)!= null){
			if(!counterMap.containsKey(key)){
				//new one
					int val =1;
					if(dic.get(key).toString() ==""){
						val =0;
					}
					tempMap.put(dic.get(key).toString(), val);
					counterMap.put(key, tempMap);
			}
			else{

				//exists
				tempMap = counterMap.get(key);
				if(tempMap.containsKey(dic.get(key).toString())){
					tempMap.replace(dic.get(key).toString(), tempMap.get(dic.get(key).toString()), tempMap.get(dic.get(key).toString())+1);
					counterMap.replace(key, tempMap);
				}
				else{
					int val =1;
					if(dic.get(key).toString() ==""){
						val =0;
					}
					tempMap.put(dic.get(key).toString(), val);
					counterMap.put(key, tempMap);
				}


			}
		 }

		 }
			
		}
		for (Character key : counterMap.keySet()) {
			Map<String, Integer> values = counterMap.get(key);
			int max =0;
			for (String keyStr : values.keySet()){
				if (values.get(keyStr) > max){
					max = values.get(keyStr);
				}

			}
			map.put(key, max);


			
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
