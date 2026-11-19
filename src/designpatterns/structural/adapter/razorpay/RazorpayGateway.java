package designpatterns.structural.adapter.razorpay;

public class RazorpayGateway {
		 public String payByCC(String creditCard, String cvv, String exp) {
			System.out.println("Payment done by razorpay");
			return "123";
		}
		
		public boolean checkPaymentStatus(String id) {
			return false;
		}
}
