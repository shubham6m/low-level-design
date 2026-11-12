package designpatterns.factory.simplefactory;

public class TaxCalculatorFactory {

	public static TaxAlgorithm getTaxAlgorithm(TaxRegime regime) {
		switch (regime) {
		case OLD:
			return new OldClassAlgorithm();
		case NEW:
			return new NewClassAlgorithm();
		}
		
		throw new RuntimeException("Invalid regime" + regime);
	}
}
