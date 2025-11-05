package com.in28minutes.spring.learn_spring_framework.enterprise.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.in28minutes.spring.learn_spring_framework.enterprise.business.MyBusinessService;

@Component
public class MyWebController {
	
	@Autowired
	private MyBusinessService myBusinessService;
	
//	@Autowired
//	public MyWebController(MyBusinessService myBusinessService) {
//		super();
//		System.out.println("myBusinessService:");
//		this.myBusinessService = myBusinessService;
//	}
//
//	@Autowired
//	public void setMyBusinessService(MyBusinessService myBusinessService) {
//		this.myBusinessService = myBusinessService;
//	}


	public long returnValueFromBusinessService() {
		
		return myBusinessService.calculateSum();
	}
	
	

}

