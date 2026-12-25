package com.cat.service;

import java.util.List;

import com.cat.exception.TouristNotFoundException;
import com.cat.model.Tourist;

public interface ITouristMngmt 
{
	public String regsiterTourist(Tourist tourist);
	
	public List<Tourist> fetchAllTourists();
	
	public Tourist fetchTouristById(Integer id);
	
	public String updateTouristByDetails(Tourist tourist);
	
	public String updateTouristById(Integer id,Double budgetHike);
	
	public String deleteTouristById(Integer id);
}
