package com.automobile.twowheeler.FourWheeler;

import com.automobile.vehicle;

public class Ford extends vehicle {
	public int speed() {
		return 247;
	}
	
	public int tempControl() {
		System.out.println("provides facility to control the air conditioning device which is available in the car");
		return 1;
	}

	@Override
	public String getModelName() {
		// TODO Auto-generated method stub
		return "Ecosport";
	}

	@Override
	public String getRegistrationNumber() {
		// TODO Auto-generated method stub
		return "1-23-3456";
	}

	@Override
	public String getOwnerName() {
		// TODO Auto-generated method stub
		return "Rajesh";
	}
	
	
	
}
