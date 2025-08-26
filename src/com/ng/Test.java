package com.ng;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class Test {

	public static void main(String[] args) {;
	Map<String,Integer> map = new LinkedHashMap<>();
	map.put("a", 100);
	map.put("b",200);
	map.put("d", 150);
	map.put("c", 101);
	System.out.println(map);
	//		Map<String,Integer> sorted = new TreeMap<>(map);
	//Map<String, Integer> stortedMap = map.entrySet().stream().sorted((e1,e2)->e1.getValue().compareTo(e2.getValue())).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(e1,e2)->e1,LinkedHashMap::new));

	Map<String, Integer> stortedMap = map.entrySet().stream().sorted(Comparator.comparingInt(Map.Entry::getValue)).collect(Collectors.toMap(Map.Entry::getKey,Map.Entry::getValue,(e1,e2)->e1,LinkedHashMap::new));
	System.out.println(stortedMap);
	}
}