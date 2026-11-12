package designpatterns.factory.simplefactory;

// step 2  : create concrete classes
public class OldClassAlgorithm implements TaxAlgorithm {

	@Override
	public Double calculateTax(SalaryDetails details) {
		return 0.4 * details.getBasePay() + 0.2 * details.getHra();
	}

}
