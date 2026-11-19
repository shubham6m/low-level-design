package designpatterns.structural.adapter;

public class Flipkart {
		private PaymentGateway paymentGateway;
		
		public Flipkart(PaymentGateway paymentGateway) {
			this.paymentGateway = paymentGateway;
		}
		public void makePaymentViaCC(String cardNumber, int cvv, int expMonth, int expYear) {
			Long transactionId = paymentGateway.payViaCC(cardNumber, cvv, expMonth, expYear);
			
			while(!paymentGateway.getStatus(transactionId)
						.equals(PaymentStatus.SUCCESS)) {
				System.out.println("Waiting......");
			}
	
		}
}
