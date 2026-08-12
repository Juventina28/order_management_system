package application;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

import entities.Client;
import entities.Order;
import entities.OrderStatus;
import entities.Product;
import services.OrderItem;

public class Program {

	public static void main(String[] args) throws ParseException {
		
		Locale.setDefault(Locale.US);
		SimpleDateFormat sdf = new SimpleDateFormat("DD/MM/YYYY");
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Enter cliente data:");
		System.out.print("Name: ");
		String name =sc.nextLine();
		System.out.print("Email: ");
		String email = sc.nextLine();
		System.out.print("Birth date (DD/MM/YYYY): ");
		Date birthDay = sdf.parse(sc.next());
		System.out.println("Enter order data: ");
		System.out.print("Status: ");
		OrderStatus status = OrderStatus.valueOf(sc.next());
		
		Client client = new Client(name, email, birthDay);
		Order order = new Order(status, client);
		
		System.out.println("How many items to this order? ");
		int quantityItems = sc.nextInt();
		
		for(int i=1; i<=quantityItems; i++) {
			System.out.println("Enter #"+i+" item data:");
			System.out.print("Product name: ");
			String nameProduct = sc.next();
			System.out.print("Product price: ");
			double price = sc.nextDouble();
			System.out.print("Quantity: ");
			int quantityProduct = sc.nextInt();
			
			OrderItem orderItem = new OrderItem(quantityProduct, new Product(nameProduct, price));
			order.addItem(orderItem);
		}
		
		System.out.println("ORDER SUMMARY:\n"+order);
		sc.close();
	}

}
