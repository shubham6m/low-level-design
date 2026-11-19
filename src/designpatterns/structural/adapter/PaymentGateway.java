package designpatterns.structural.adapter;

public interface PaymentGateway {
		Long payViaCC(String cardNumber, int cvv, int expMonth, int expYear);
		
		PaymentStatus getStatus(Long id); 
}
