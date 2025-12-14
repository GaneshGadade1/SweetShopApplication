package com.sweetshop.service;

import java.util.ArrayList;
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
	 
	 public List<Sweet>searchSweets(String name,String category,Double minPrice,Double maxPrice)
	 {

		    List<Sweet> allSweets = sRepo.findAll();
		    List<Sweet> result = new ArrayList<>();

		 
		 for(Sweet sweet:allSweets)
		 {
			 if(name!=null && !sweet.getName().equalsIgnoreCase(name))
			 {
				 continue;
			 }
			 if(category!=null && !sweet.getCategory().equalsIgnoreCase(category))
			 {
				 continue;
			 }
			 if (minPrice != null && sweet.getPrice() < minPrice) 
			 {
		         continue;
		     }

		     if (maxPrice != null && sweet.getPrice() > maxPrice) 
		     {
		            continue;
		     }
		     
		     result.add(sweet);
		 }
		 return result;
	 }
	 
	 public void deleteSweetById(Long id)
	 {
		 Sweet sweet = sRepo.findById(id);
		 if (sweet == null) 
		 {
		        throw new IllegalArgumentException("Sweet not found");
		 }

		    sRepo.deleteById(id);
		}

	 public Sweet updateSweet(Long sweetId, Sweet updatedSweet) 
	 {
		 Sweet existingSweet = sRepo.findById(sweetId);

		    if (existingSweet == null) {
		        throw new IllegalArgumentException("Sweet not found");
		    }

		    if (updatedSweet.getPrice() < 0 || updatedSweet.getQuantity() < 0) {
		        throw new IllegalArgumentException("price or quantity can not be negative:");
		    }

		    existingSweet.setName(updatedSweet.getName());
		    existingSweet.setCategory(updatedSweet.getCategory());
		    existingSweet.setPrice(updatedSweet.getPrice());
		    existingSweet.setQuantity(updatedSweet.getQuantity());

		    return sRepo.save(existingSweet);
	 }
	 
	 public Sweet purchaseSweet(Long id, int quantity) {

		    Sweet sweet = sRepo.findById(id);

		    if (sweet == null) {
		        throw new IllegalArgumentException("Sweet not found");
		    }
		    if (quantity <= 0) {
		        throw new IllegalArgumentException("Invalid quantity");
		    }
		    if (sweet.getQuantity() < quantity) {
		        throw new IllegalArgumentException("Insufficient stock");
		    }

		    sweet.setQuantity(sweet.getQuantity() - quantity);
		    return sRepo.save(sweet);
		}

		public Sweet restockSweet(Long id, int quantity) {

		    Sweet sweet = sRepo.findById(id);

		    if (sweet == null) {
		        throw new IllegalArgumentException("Sweet not found");
		    }
		    if (quantity <= 0) {
		        throw new IllegalArgumentException("Invalid quantity");
		    }

		    sweet.setQuantity(sweet.getQuantity() + quantity);
		    return sRepo.save(sweet);
		}


}
