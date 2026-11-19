
package designpatterns.structural.adapter;

public class Client {
		public static void main(String a[]) {
			Flipkart flipkart = new Flipkart(new RazorpayPayementGatewayAdapter());
			Flipkart ob = new Flipkart(new PayUPaymentGatewayAdapter());
		}
}
