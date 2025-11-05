package com.in28minutes.mockito.mockito_demo.business;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.InjectMocks;
import org.mockito.Mock;

@ExtendWith(MockitoExtension.class)
public class SomeBusinessImplMockitoTest {
	
	@Mock
	private DataService dataServiceMock;
	
	@InjectMocks
	private SomeBusinessImpl someBusinessImpl;
	

	@Test
	void testFindGreatestOfAllData1()
	{
		when(dataServiceMock.retrivaAllData()).thenReturn(new int[] {25,35,45});		
		assertEquals(45,someBusinessImpl.findTheGreatestFromAllData());
	}
	
	@Test
	void testFindGreatestOfAllData2()
	{
		when(dataServiceMock.retrivaAllData()).thenReturn(new int[] {10});		
		assertEquals(10,someBusinessImpl.findTheGreatestFromAllData());
	}
}
	




