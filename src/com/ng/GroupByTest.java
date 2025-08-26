package com.ng;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.ng.model.Emp;

public class GroupByTest {

	public static void main(String[] args) {
		List<Emp> list = new ArrayList();
		list.add(new Emp(100,"raj",10));
		list.add(new Emp(101,"vijay",10));
		list.add(new Emp(102,"ashok",20));
		list.add(new Emp(103,"raj",30));
		list.add(new Emp(104,"raj",30));
		Map<Integer, Map<Integer,List<Emp>>> map = list.stream().collect(Collectors.groupingBy(Emp::getGid,Collectors.groupingBy(Emp::getId)));
		map.entrySet().stream().forEach(System.out::println);
	}

}
