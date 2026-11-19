package designpatterns.structural.adapter;

import designpatterns.structural.adapter.payumoney.PayUGateway;
import designpatterns.structural.adapter.payumoney.PayUGatewayStatus;

public class PayUPaymentGatewayAdapter  implements PaymentGateway{
	
	// create the object of pay U payment gateway class
	private PayUGateway payUGateway = new PayUGateway();
	
	@Override
	public Long payViaCC(String cardNumber, int cvv, int expMonth, int expYear) {
		Long cardNumberLong = Long.valueOf(cardNumber);
		Long cvvLong = Long.valueOf(cvv);
		Long exp = Long.valueOf(expMonth) + Long.valueOf(expYear);
		
		String ccPayment = payUGateway.makeCCPayment(cardNumberLong, cvvLong, exp);
		
		return Long.parseLong(ccPayment);
	}

	@Override
	public PaymentStatus getStatus(Long id) {
			PayUGatewayStatus payUGatewayStatus  = payUGateway.checkPaymentStatus();
			if(payUGatewayStatus == PayUGatewayStatus.SUCCESS) {
				return PaymentStatus.SUCCESS;
			}
			return PaymentStatus.FAILURE;
	}
		
}
