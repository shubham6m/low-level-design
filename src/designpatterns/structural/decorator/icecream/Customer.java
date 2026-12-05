package designpatterns.structural.decorator.icecream;
public class Customer {
		public  static void main(String a[]) {
			
			// create 2 new flavour of icecream then use the same icream to add new flavours
			// chocobar = bluecone + 2 chocolate scoop , so the object look like
			IcecreamCone chocobar = new ChocolateScoop(new ChocolateScoop(new BlueCone()));
			
			// now add one more scoop of vanilla in chocobar then
			IcecreamCone addChocoscoop = new ChocolateScoop(chocobar);
			
			IcecreamCone icecreamCone = 
					new VanillaScoop(
						new ChocolateScoop(
							new VanillaScoop(
									new OrangeCone()
											)
								)
					);
		
		
		System.out.println(icecreamCone.getCost());
		System.out.println(icecreamCone.getConstituents());
		
		}
		
}
