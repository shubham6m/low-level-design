package designpatterns.structural.decorator.icecream;

public class ChocolateScoop implements IcecreamCone{
		private IcecreamCone icecreamCone;
		
		public ChocolateScoop(IcecreamCone icecreamCone) {
			this.icecreamCone = icecreamCone;
		}
		
		@Override()
		public int getCost() {
			return icecreamCone.getCost() + 20;
		}
		
		@Override
		public String getConstituents() {
			return icecreamCone.getConstituents() + " " + "chocolate" ;
		}
}	
