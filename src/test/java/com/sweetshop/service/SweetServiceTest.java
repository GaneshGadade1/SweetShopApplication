package com.sweetshop.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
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
	
	
	@Test
	void shouldReturnAllSweets()
	{

	    List<Sweet> sweets = List.of(
	            new Sweet(1L, "ladoo", "indian", 10.0, 50),
	            new Sweet(2L, "barfi", "indian", 15.0, 30)
	    );

	    when(sweetRepository.findAll()).thenReturn(sweets);

	    List<Sweet> result = sweetService.getAllSweets();

	    assertEquals(2, result.size());
	    assertEquals("ladoo", result.get(0).getName());
	}
	
	

}
