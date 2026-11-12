package designpatterns.factory.simplefactory;

import javax.management.RuntimeErrorException;

import com.sun.org.apache.bcel.internal.generic.RETURN;

import sun.util.resources.cldr.ext.CurrencyNames_en_RW;

public class TaxCalcualatorFactory {
		public static TaxAlgorithm getTaxAlgorithm(TaxRegime regime) {
			switch (regime){
			case OLD: 
				return new OldClassAlgorithm();
			
			case  NEW: 
				return new NewClassAlgorithm();
				
			}
				throw new RuntimeErrorException(null, "Unexpected value: " + regime);
			}
		}
}
