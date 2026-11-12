package designpatterns.factory.simplefactory;

import javax.management.RuntimeErrorException;
// calculating tax + switch on bases of regime : so SRP violates
public class TaxCalculator {
		public static Double calculateTax(TaxRegime regime, SalaryDetails details) {
				return TaxCalcualatorFactory
							.getTaxAlgorithm(regime)
							.calculateTax(details);
		}
}
