package designpatterns.factory.simplefactory;

public class NewClassAlgorithm implements TaxAlgorithm {
	// step 2 : concrete classes
		@Override
		public Double calculateTax(SalaryDetails details) {
				return 0.4*details.getBasePay() + 0.2*details.getHra() + 0.1*details.getLta();
		}
}
