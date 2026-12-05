package designpatterns.structural.decorator.pizza;

public class Customer {
		public static void main(String args[]) throws Exception {
//				Pizza topPizza =new ThinBase(new Capsicum( new ThinBase(new ThinBase())));
				Pizza topPizza = new Onion(new NormalBase(new NormalBase()));
				
				System.out.println(topPizza.getPrice());
				System.out.println(topPizza.getFlavour());
		}
}
