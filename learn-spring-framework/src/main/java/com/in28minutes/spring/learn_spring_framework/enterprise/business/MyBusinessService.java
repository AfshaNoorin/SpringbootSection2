package com.in28minutes.spring.learn_spring_framework.enterprise.business;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.in28minutes.spring.learn_spring_framework.enterprise.data.MyDataService;

@Component
public class MyBusinessService
{
	@Autowired
	private MyDataService dataService;
	
	public int calculateSum()
	{
		List<Integer> list=dataService.getData();
		int sum=list.stream().reduce(Integer::sum).get();
		return sum;
	}

}

