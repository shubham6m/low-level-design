package designpatterns.prototype;

import java.util.*;

import constructorchaining.Parent;

public class Client {

	public static void main(String[] args) {
		Bird bird1 = new Bird();
		bird1.setColor("Black");
		bird1.setName("pigeon");
		bird1.setWeight(20);
		
		Sparrow sparrow1 = new Sparrow();
		sparrow1.setLegSize("small");
		
		Crow crow1 = new Crow();
		crow1.setSound("kaw");
				
		List<Bird> birds = List.of(
				bird1,
				sparrow1,
				crow1
				);
		
		List<Bird> children = new ArrayList<>();
		
		// use parent 
		for(Bird parent : birds) {
			children.add(parent.clone());
		}
		
		System.out.println("Done!!");
		
		
		// using registry
		Crow sweetsoundcrow = new Crow();
		sweetsoundcrow.setSound("sweet sound crow");

		Sparrow longlegsparrow = new Sparrow();
		longlegsparrow.setLegSize("long leg");
		
		BirdRegistry listBirdRegistry = new BirdRegistry();
		listBirdRegistry.registerBird("sweetsoundcrow", sweetsoundcrow);
		listBirdRegistry.registerBird("longlegsparrow", longlegsparrow);
		
		List<String> getBirdsList = List.of(
				"sweetsoundcrow",
				"longlegsparrow"
				);
		
		List<Bird> requestedBirds = new ArrayList<>();
		
		for(String birdString : getBirdsList) {
			requestedBirds.add(listBirdRegistry.getBird(birdString));
		}
		
		System.out.println("Done!!");
	}

}
