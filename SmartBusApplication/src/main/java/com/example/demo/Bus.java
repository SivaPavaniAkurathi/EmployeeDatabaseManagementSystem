package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Bus
{

	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String busName;
	    private String busNumber;

	    private String source;
	    private String destination;

	    private String departureTime;
	    private String arrivalTime;

	    private double price;

	    private int availableSeats;

	    public Bus() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public String getBusName() {
	        return busName;
	    }

	    public void setBusName(String busName) {
	        this.busName = busName;
	    }

	    public String getBusNumber() {
	        return busNumber;
	    }

	    public void setBusNumber(String busNumber) {
	        this.busNumber = busNumber;
	    }

	    public String getSource() {
	        return source;
	    }

	    public void setSource(String source) {
	        this.source = source;
	    }

	    public String getDestination() {
	        return destination;
	    }

	    public void setDestination(String destination) {
	        this.destination = destination;
	    }

	    public String getDepartureTime() {
	        return departureTime;
	    }

	    public void setDepartureTime(String departureTime) {
	        this.departureTime = departureTime;
	    }

	    public String getArrivalTime() {
	        return arrivalTime;
	    }

	    public void setArrivalTime(String arrivalTime) {
	        this.arrivalTime = arrivalTime;
	    }

	    public double getPrice() {
	        return price;
	    }

	    public void setPrice(double price) {
	        this.price = price;
	    }

	    public int getAvailableSeats() {
	        return availableSeats;
	    }

	    public void setAvailableSeats(int availableSeats) {
	        this.availableSeats = availableSeats;
	    }
	}
