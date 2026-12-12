package designpatterns.behavioural.strategy.aftertwo;

public class Main {
	public static void main(String a[]) {
		PathCalculationStrategyRegistry pathCalculationStrategyRegistry = new PathCalculationStrategyRegistry();

		pathCalculationStrategyRegistry.register(TransportMode.CAR, new CarPathCalculationStrategy());
		pathCalculationStrategyRegistry.register(TransportMode.BIKE, new BikePathCalculationStrategy());
		pathCalculationStrategyRegistry.register(TransportMode.WALK, new WalkPathCalculationStrategy());
		
		GoogleMaps googleMaps = new GoogleMaps(pathCalculationStrategyRegistry);
	}
}
