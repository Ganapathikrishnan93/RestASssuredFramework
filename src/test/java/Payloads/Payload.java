package Payloads;

import java.util.Random;

import com.github.javafaker.Faker;

import POJOS.Product;

public class Payload {
	
	private static  final Faker faker=new Faker();
	
	private static final Random random=new Random();
	
	private static final String categories[]= {"electronics", "furniture", "clothing", "books", "beauty"};	
	
	public static Product productPayload()
	{
		String name=faker.commerce().productName();
		double price=Double.parseDouble(faker.commerce().price());
		String description=faker.lorem().sentence();
		String imageUrl="https://i.pravatar.cc/100";
		String category=categories[random.nextInt(categories.length)];
		
//		new Product(name, price, description, imageUrl, category);
		return new Product(name, price, description, imageUrl, category);
	}

}
