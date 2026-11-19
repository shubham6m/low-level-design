package designpatterns.structural.adapter.payumoney;

public class PayUGateway {
		public String makeCCPayment(Long creditCard, Long cvv, Long expiry) {
				return "Payment is done successfully";
		}
		public PayUGatewayStatus checkPaymentStatus() {
			return PayUGatewayStatus.SUCCESS;
		}
}
