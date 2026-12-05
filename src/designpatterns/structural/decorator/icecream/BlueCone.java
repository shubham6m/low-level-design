package designpatterns.structural.decorator.icecream;

public class BlueCone implements IcecreamCone{
		
	@Override
	public int getCost() {
		return 5;
	}

	@Override
	public String getConstituents() {
		return "Blue Cone";
	}
}
