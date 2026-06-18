package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BusService
{
	 @Autowired
	    private BusRepository busRepository;

	    public Bus saveBus(Bus bus) {
	        return busRepository.save(bus);
	    }

	    public List<Bus> searchBus(String source,
	                               String destination) {

	        return busRepository.findBySourceAndDestination(
	                source,
	                destination
	        );
	    }

	    public List<Bus> getAllBuses() {
	        return busRepository.findAll();
	    }

	    public Bus getBus(Long id) {
	        return busRepository.findById(id).orElse(null);
	    }
}
