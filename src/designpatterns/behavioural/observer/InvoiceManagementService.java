package designpatterns.behavioural.observer;

public class InvoiceManagementService implements Subscriber<Order> {

	InvoiceManagementService() {
		// TODO Auto-generated constructor stub
		Flipkart.registerSubscriber(Events.ORDER_PLACED, this);
		Flipkart.registerSubscriber(Events.ORDER_CANCELLED, this);
	}

	@Override
	public void listen(Events events, Order order) {
		// TODO Auto-generated method stub
		if (events == Events.ORDER_CANCELLED) {
			cancelInvoice(order);
		} else if (events == Events.ORDER_PLACED) {
			generateInvoice(order);
		}
	}

	public void generateInvoice(Order order) {
		System.out.println("Generate an invoice..");
	}

	public void cancelInvoice(Order order) {
		System.out.println("Cancel an invoice..")
	}
}
