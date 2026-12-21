package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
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
		Map<Character, Map<String, Integer>> mapOfMaps = new HashMap<>();
		Map<Character, Integer> resultMap = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				Set<String> valueSet = entry.getValue();
				Map<String, Integer> innerMap = mapOfMaps.get(key);
				if (innerMap == null) {
					innerMap = new HashMap<>();
					mapOfMaps.put(key, innerMap);
				}
				for (String value : valueSet) {
					Integer count = innerMap.get(value);
					if (count == null) {
						count = 0;
					}
					innerMap.put(value, count + 1);
				}
			}
		}
		for (Map.Entry<Character, Map<String, Integer>> entry : mapOfMaps.entrySet()) {
			Character key = entry.getKey();
			Map<String, Integer> innerMap = entry.getValue();
			int maxCount = 0;
			for (int count : innerMap.values()) {
				if (count > maxCount) {
					maxCount = count;
				}
			}
			resultMap.put(key, maxCount);
		}
		return resultMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> comparator = new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				return Double.compare(Math.cos(a % p), Math.cos(b % p));
			}
		};
		Collections.sort(result, comparator);
		return result;
	}
}
