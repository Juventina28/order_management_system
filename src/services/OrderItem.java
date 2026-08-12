package services;

import entities.Product;

public class OrderItem {
	
	private Integer quantity;
	private Double price;
	private Product product;
	
	
	public OrderItem() {
		
	}
	public OrderItem(Integer quantity, Product product) {
		this.quantity = quantity;
		this.product=product;
		this.price =product.getPrice();
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public Double subTotal() {
		return price*quantity;
	}
	
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append(product.toString());
		sb.append(" Quantity: "+quantity);
		sb.append(" Subtotal: "+subTotal());
		
		return sb.toString();
	}
}
