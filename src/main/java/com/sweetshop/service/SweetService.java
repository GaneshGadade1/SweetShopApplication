package com.sweetshop.service;

import com.sweetshop.model.Sweet;
import com.sweetshop.repository.ISweetRepository;

public class SweetService 
{
	private ISweetRepository sRepo;
	
	
	 public SweetService(ISweetRepository sRepo) 
	 {
	        this.sRepo = sRepo;
	 }
	 
	 public Sweet addSweet(Sweet sweet) 
	 {
		 return sRepo.save(sweet);
 
	 }
}
