package designpatterns.behavioural.strategy.aftertwo;

import java.util.HashMap;
import java.util.Map;

public class PathCalculationStrategyRegistry {
		// a registry has 2 methods one is get & one is put
		private Map<TransportMode, PathCalculationStrategy> strategies = new HashMap<>();
		
		public  void register(TransportMode mode, PathCalculationStrategy strategy) {
			strategies.put(mode, strategy);
		}
		
		public PathCalculationStrategy get(TransportMode mode) {
			return strategies.get(mode);
		}
}
