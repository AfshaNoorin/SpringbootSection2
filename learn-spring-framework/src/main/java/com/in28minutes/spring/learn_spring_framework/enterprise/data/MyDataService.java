package com.in28minutes.spring.learn_spring_framework.enterprise.data;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class MyDataService
{
	public List<Integer> getData()
	{
		return Arrays.asList(1,55,77,33,44);
	}

}