package designpatterns.structural.decorator.icecream;

public class VanillaScoop implements IcecreamCone{
	
		private IcecreamCone icecreamCone;
		
		public VanillaScoop(IcecreamCone icecreamCone) {
//			add validation
			if(icecreamCone == null) {
				throw new NullPointerException();
			}
			this.icecreamCone = icecreamCone;
		}
		
		@Override
		public int getCost() {
			return icecreamCone.getCost() + 10;
		}
		
		@Override
		public String getConstituents() {
			return icecreamCone.getConstituents() + " " + "vanilla";
		}
}	
