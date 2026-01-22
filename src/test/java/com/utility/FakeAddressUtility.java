package com.utility;

import java.util.Locale;

import com.github.javafaker.Faker;
import com.ui.pojo.AddressPOJO;

public class FakeAddressUtility {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		getFakeAddress();
	}
	
	public static AddressPOJO getFakeAddress()
	{
		Faker faker = new Faker(Locale.US);
		System.out.println(faker.phoneNumber().cellPhone());
		
		 AddressPOJO addressPOJO = new AddressPOJO(faker.company().name(), faker.address().buildingNumber(), faker.address().streetAddress(),
				 faker.address().cityName(), faker.numerify("#####"), faker.phoneNumber().cellPhone(), 
				 faker.phoneNumber().cellPhone(), "other", faker.address().state(), 0);
		 return addressPOJO;
	}

}
