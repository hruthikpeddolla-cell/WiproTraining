package com.automobile.twowheeler.FourWheeler;

import com.automobile.vehicle;

public class Logan extends vehicle {
	public int speed() {
		return 250;
	}
	public int gps() {
		System.out.println("provides facility to control the gps device");
		return 1;
	}
	@Override
	public String getModelName() {
		// TODO Auto-generated method stub
		return "Thar";
	}
	@Override
	public String getRegistrationNumber() {
		// TODO Auto-generated method stub
		return "1234";
	}
	@Override
	public String getOwnerName() {
		// TODO Auto-generated method stub
		return "Anil";
	}
	
	
	
	
}
