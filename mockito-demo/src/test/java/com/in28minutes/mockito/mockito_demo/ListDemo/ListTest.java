package com.in28minutes.mockito.mockito_demo.ListDemo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class ListTest {
	
	@Test
	 void simpleTestList()
	{
		List listMock=mock(List.class);
		when(listMock.size()).thenReturn(3);
		assertEquals(3,listMock.size());
	}
	
	@Test
	 void multipleTestList()
	{
		List listMock=mock(List.class);
		when(listMock.size()).thenReturn(3).thenReturn(4);
		assertEquals(3,listMock.size());
		assertEquals(4,listMock.size());
		assertEquals(4,listMock.size());
		assertEquals(4,listMock.size());


	}
	
	@Test
	 void specificParameters()
	{
		List listMock=mock(List.class);
		when(listMock.get(0)).thenReturn("return something");
		assertEquals("return something",listMock.get(0));
		assertEquals(null,listMock.get(1));

	}
	
	
	@Test
	 void genericParameters()
	{
		List listMock=mock(List.class);
		when(listMock.get(Mockito.anyInt())).thenReturn("return something");
		assertEquals("return something",listMock.get(0));
		assertEquals("return something",listMock.get(1));

	}
	

}
