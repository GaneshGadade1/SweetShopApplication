package com.sweetshop.service;

import java.util.List;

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
		 if(sweet.getPrice()<0 || sweet.getQuantity()<0)
		 {
			 throw new IllegalArgumentException("price or quantity can not be negative:");
		 }
		 return sRepo.save(sweet);
	 }
	 
	 public List<Sweet> getAllSweets() 
	 {
	        return sRepo.findAll();
	 }
}
