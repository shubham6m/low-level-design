package designpatterns.behavioural.strategy.afterone;

public class PathCalculationStrategyFactory {
	public PathCalculationStrategy getCalculationPathStrategy(TransportMode mode) {
		if (mode == TransportMode.BIKE) {
			return new WalkPathCalculationStrategy();
		} else if (mode == TransportMode.BIKE) {
			return new BikePathCalculationStrategy();
		} else if (mode == TransportMode.CAR) {
			return new CarPathCalculationStrategy();
		}
		return null;
	}
}
