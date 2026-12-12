package designpatterns.behavioural.strategy.afterone;

public class GoogleMaps {
	private PathCalculationStrategyFactory pathCalculationStrategyFactory;

	public void findPath(String from, String to, TransportMode mode) {
		PathCalculationStrategy pathCalculationStrategy = new PathCalculationStrategyFactory()
				.getCalculationPathStrategy(mode);
		pathCalculationStrategy.calculatePath(from, to);
	}
}
