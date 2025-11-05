package com.in28minutes.mockito.mockito_demo.business;

public class SomeBusinessImpl {
	
	private DataService dataService;

	
	public SomeBusinessImpl(DataService dataService) {
		super();
	this.dataService=dataService;
	}

	
	public int findTheGreatestFromAllData()
	{
		int data[]=dataService.retrivaAllData();
		int greatestValue=Integer.MIN_VALUE;
		for(int val:data)
		{
			if(val>greatestValue)
			{
				greatestValue=val;
			}
		}
		
		return greatestValue;
		
	
	}
	

}

interface DataService
{
 int[] retrivaAllData();	
}
