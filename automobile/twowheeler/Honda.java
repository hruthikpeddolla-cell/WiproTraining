package com.automobile.twowheeler;

import com.automobile.vehicle;

public class Honda extends vehicle {
	public int getSpeed() {
		return 100;
	}
	
	public void radio() {
		System.out.println("provide facility to control the radio device");
	}

	public String getModelName() {
		return "Civic";
	}

	public String getRegistrationNumber() {
		return "TS 16 H 1234";
	}

	public String getOwnerName() {
		return "Rohith";
	}
	
	public void cdPlayer() {
		System.out.println("Provides facility to control cd player which available in the car");
	}
	
	public static void main(String [] args) {
		Honda h2 = new Honda();
		Hero h1 = new Hero();
		System.out.println("The Bike");
		System.out.println(h1.getSpeed());
		System.out.println(h1.getModelName());
		h1.radio();
		System.out.println(h1.getOwnerName());
		System.out.println(h1.getRegistrationNumber());
		
		System.out.println("-----------------------");
		
		System.out.println("The Car");
		System.out.println(h2.getSpeed());
		System.out.println(h2.getModelName());
		h2.radio();
		System.out.println(h2.getOwnerName());
		System.out.println(h2.getRegistrationNumber());
		h2.cdPlayer();
	}
}
