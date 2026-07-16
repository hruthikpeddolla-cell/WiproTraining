package com.automobile.twowheeler.FourWheeler;

public class TestFourwheeler {
	public static void main(String [] args) {
		
		Logan lo = new Logan();
		Ford fo = new Ford();
		
		System.out.println(lo.speed());
		System.out.println(lo.getModelName());
		System.out.println(lo.getOwnerName());
		System.out.println(lo.getRegistrationNumber());
		lo.gps();
		
		System.out.println("--------------");
		
		System.out.println(fo.speed());
		System.out.println(fo.getModelName());
		System.out.println(fo.getOwnerName());
		System.out.println(fo.getRegistrationNumber());
		fo.tempControl();
		
	}
}
