package designpatterns.behavioural.strategy.aftertwo;

public class GoogleMaps {
	private PathCalculationStrategyRegistry pathCalculationStrategyRegistry;
	
	public GoogleMaps(PathCalculationStrategyRegistry registry) {
		this.pathCalculationStrategyRegistry = registry;
	}

	public void findPath(String from, String to, TransportMode mode) {
		PathCalculationStrategy pathCalculationStrategy = new PathCalculationStrategyRegistry().get(mode);
		
		pathCalculationStrategy.calculatePath(from, to);
	}
}
