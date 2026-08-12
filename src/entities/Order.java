package entities;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import services.OrderItem;

public class Order {
	
	SimpleDateFormat sdf = new SimpleDateFormat("DD/MM/YYYY HH:mm:ss");
	
	private Date moment;
	private OrderStatus status;
	private Client client;
	
	List<OrderItem> orderItems = new ArrayList<>();
	public Order() {
	}
	public Order(OrderStatus status, Client client) {
		this.moment = new Date();
		this.status = status;
		this.client = client;
	}
	public Date getMoment() {
		return moment;
	}
	public OrderStatus getStatus() {
		return status;
	}
	public void setStatus(OrderStatus status) {
		this.status = status;
	}
	public List<OrderItem> getOrderItems() {
		return orderItems;
	}
	public Client getClient() {
		return client;
	}
	public void setClient(Client client) {
		this.client = client;
	}
	public void addItem(OrderItem item) {
		orderItems.add(item);
	}
	public void removeItem(OrderItem item) {
		orderItems.remove(item);
	}
	public Double total() {
		double total = 0;
		for(OrderItem o: orderItems) {
			total += o.subTotal();
		}
		return total;
	}
	public String toString() {
		StringBuilder sbd = new StringBuilder();
		sbd.append("Order momment: "+ sdf.format(moment));
		sbd.append("\nOrder status: "+status);
		sbd.append("\nClient: "+client.toString());
		sbd.append("\nOrder Items: ");
		for(OrderItem o:orderItems) {
			sbd.append(o.toString());
			sbd.append("\n");
		}
		sbd.append("\nTotal price: "+total());
		return sbd.toString();
	}
}
