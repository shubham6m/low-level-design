package designpatterns.structural.decorator.icecream;

public class OrangeCone implements IcecreamCone{
		
		@Override
		public int getCost() {
			return 5;
		}
		

		@Override
		public String getConstituents() {
			return "Orange cone";
		}
}
