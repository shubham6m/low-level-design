package designpatterns.structural.adapter;

import designpatterns.structural.adapter.razorpay.RazorpayGateway;

public class RazorpayPayementGatewayAdapter implements PaymentGateway{
	private RazorpayGateway razorpayGateway = new RazorpayGateway();

	@Override
	public Long payViaCC(String cardNumber, int cvv, int expMonth, int expYear) {
		String cvvString = String.valueOf(cvv);
		String exp = String.valueOf(expMonth) + "/" + String.valueOf(expYear);
		String answer = razorpayGateway.payByCC(cardNumber, cvvString, exp);
		
		return Long.parseLong(answer);
	}

	@Override
	public PaymentStatus getStatus(Long id) {
		boolean status = razorpayGateway.checkPaymentStatus(String.valueOf(id));
		if(status == true) {
			return PaymentStatus.SUCCESS;
		}
		
		return PaymentStatus.FAILURE;
	}
		
}
