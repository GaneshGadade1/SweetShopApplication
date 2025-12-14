package com.sweetshop.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.sweetshop.model.Sweet;
import com.sweetshop.repository.ISweetRepository;

public class SweetServiceTest 
{
	@Mock 
	private ISweetRepository sweetRepository;
	
	@InjectMocks
	private SweetService sweetService;
	
	public SweetServiceTest()
	{
		MockitoAnnotations.openMocks(this);
		
	}
	
	@Test
	void shouldAddSweetSuccessfully()
	{
		Sweet sweet=new Sweet(null,"ladoo","indian",10.0,50);
		Sweet savedSweet=new Sweet(1L,"ladoo","indian",10.0,50);
		
		when(sweetRepository.save(sweet)).thenReturn(savedSweet);
		
		Sweet result=sweetService.addSweet(sweet);
		assertNotNull(result.getId());
		assertEquals("ladoo", result.getName());
	}
	
	@Test
	void shouldThrowExceptionPriceIsNegative()
	{
		Sweet sweet=new Sweet(null,"barfi","indian",-10.0,10);
		
		IllegalArgumentException ex=assertThrows(IllegalArgumentException.class, 
				()-> sweetService.addSweet(sweet));
		
		assertEquals("price or quantity can not be negative:", ex.getMessage());
	}
	
//	@Test
//	void shouldDecreaseQuantityWhenSweetIsPurchased() 
//	{
//
//	    Sweet sweet = new Sweet(1L, "ladoo", "indian", 10.0, 5);
//
//	    when(sweetRepository.findById(1L)).thenReturn(Optional.of(sweet));
//	    when(sweetRepository.save(any(Sweet.class))).thenAnswer(i -> i.getArgument(0));
//
//	    Sweet result = sweetService.purchaseSweet(1L, 2);
//
//	    assertEquals(3, result.getQuantity());
//	}

	
}
