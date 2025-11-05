package com.in28minutes.mockito.mockito_demo.business;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SomeBusinessImplStubTest {
	

	@Test
	void testFindGreatestOfAllData1()
	{
		DataServiceStub1 dataServiceStub1=new DataServiceStub1();
		SomeBusinessImpl someBusinessImpl=new SomeBusinessImpl(dataServiceStub1);
		int result=someBusinessImpl.findTheGreatestFromAllData();
		assertEquals(25,result);
	}
	
	@Test
	void testFindGreatestOfAllData2()
	{
		DataServiceStub2 dataServiceStub2=new DataServiceStub2();
		SomeBusinessImpl someBusinessImpl=new SomeBusinessImpl(dataServiceStub2);
		int result=someBusinessImpl.findTheGreatestFromAllData();
		assertEquals(35,result);
	}
}
	
	class DataServiceStub1 implements DataService
	{

		@Override
		public int[] retrivaAllData() {
			return new int[] {25,23,11};
		}
	}
	
	class DataServiceStub2 implements DataService
	{

		@Override
		public int[] retrivaAllData() {
			return new int[] {35};
		}
	}


