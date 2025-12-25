package com.example.ofos;

import java.util.List;
import java.util.Scanner;

import com.example.ofos.models.MenuItem;
import com.example.ofos.models.Order;
import com.example.ofos.services.DataStore;
import com.example.ofos.services.MenuService;
import com.example.ofos.services.OrderService;

public class App {
private static final Scanner sc = new Scanner(System.in);
private final DataStore store;
private final MenuService menuService;
private final OrderService orderService;

public App() {
	this.store = DataStore.load(); //loads saved data from database
	this.menuService = new MenuService(store); //creates a helper for menu items
	this.orderService = new OrderService(store, menuService); //creates a helper for managing orders.
}


//seeding the menu
private void seedIfEmpty() {
	if(menuService.listAll().isEmpty()) { //checks if there is no item in the menu if there isin't add some default items in the menu.
		menuService.addItem("Chicken Pizza", 249.0, "Pizza");
		menuService.addItem("veg Pizza", 219.0, "Pizza");
		menuService.addItem("Cheese Pizza", 229.0, "Pizza");
		menuService.addItem("Veg Burger", 29.0, "Burger");
		menuService.addItem("Chicken Burger", 249.0, "Burger");
		menuService.addItem("Coca Cola", 49.0, "Beverages");
		menuService.addItem("Sprite", 49.0, "Beverages");
		}
	}

private void mainMenu() {
	while(true) {  //The menu is shown repeatedly after each action so that the user can perform multiple operation without actually restarting the app.
		System.out.println("=== Online Food Ordering (Mini Backend) ===");
		System.out.println("1. Admin Menu");
		System.out.println("2. Customer Menu");
		System.out.println("3. Exit"); // the loop will only stop when you explicitly break or return
		System.out.print("Choose: ");
		String c = sc.nextLine().trim();
		switch (c) {
		case "1": 
			adminMenu(); 
			break;
		case "2": 
			customerMenu();
			break;
		case "3":
			System.out.println("Goodbye!");
			return;
		default: 
			System.out.println("Invalid choice");
	
			}
		}
	
	}
		private void adminMenu() {
			while (true) {
			System.out.println("--- Admin ---");
			System.out.println("1. Add Menu Item");
			System.out.println("2. Remove Menu Item");
			System.out.println("3. List Menu");
			System.out.println("4. View Orders");
			System.out.println("5. Back");
			System.out.print("Choose: ");
			String c = sc.nextLine().trim();
			switch (c) {
			case "1": addMenuItem(); break;
			case "2": removeMenuItem(); break;
			case "3": listMenu(); break;
			case "4": viewOrders(); break;
			case "5": return;
			default: System.out.println("Invalid");
			}
		}
	}
		private void customerMenu() {
			System.out.print("Enter your name: ");
			String name = sc.nextLine().trim();
			Order order = orderService.createOrder(name);
			System.out.println("Created Order ID: " + order.getId());
			while (true) {
			System.out.println("--- Customer ---");
			System.out.println("1. Show Menu");
			System.out.println("2. Add Item to Order");
			System.out.println("3. View My Order");
			System.out.println("4. Checkout");
			System.out.println("5. Cancel");
			System.out.print("Choose: ");
			String c = sc.nextLine().trim();
		switch (c) {
		case "1":
			listMenu();
			break;
			
		case "2":
			addItemToOrder(order.getId());
			break;
		case "3":
			System.out.println(order);
			break;
		case "4":
			orderService.completeOrder(order.getId());
			System.out.println("Order placed. Total:₹" + order.getTotalAmount());
			return;
		case"5":
			System.out.println("Order Cancelled");
			return;
		default:
			System.out.println("Invalid");
		}
		
	}
}

private void addMenuItem() {
	System.out.println("Name: ");
	String name = sc.nextLine().trim();
	
	System.out.println("Price: ");
	double price = Double.parseDouble(sc.nextLine().trim());
	
	System.out.println("Category: ");
	String cat= sc.nextLine().trim();
	
	MenuItem m = menuService.addItem(name, price, cat);
	System.out.println("Added: "+ m);
	}

private void removeMenuItem() {
System.out.print("Menu item id to remove: "); int id = Integer.parseInt(sc.nextLine().trim());
boolean ok = menuService.removeItem(id);
System.out.println(ok ? "Removed" : "Not found");
}

private void listMenu() {
	List<MenuItem> all = menuService.listAll();
	if(all.isEmpty())
		System.out.println("Menu is empty");
	else
		all.forEach(System.out::println);
}

private void viewOrders() {
	List<Order> orders = orderService.listOrders();
	if(orders.isEmpty())
		System.out.println("No orders yet");
	else
		orders.forEach(System.out::println);
}

private void addItemToOrder(int orderId) {
	listMenu();
	
	System.out.println("Menu item id: ");
	int mid = Integer.parseInt(sc.nextLine().trim());
	
	System.out.println("Quantity: ");
	int qty = Integer.parseInt(sc.nextLine().trim());
	
	boolean ok = orderService.addItemToOrder(orderId,mid,qty);
	
	System.out.println(ok? "Added to order" : "Failed to add(check ids)");
}
public static void main(String[] args) {
	App app = new App();
	app.seedIfEmpty();
	app.mainMenu();
}
}

/*String cat = sc.nextLine().trim(); here sc.nextLine
 * Reads the entire line of input from the Scanner object sc until the user presses Enter.
 * .trim() removes the extra white spaces from the trailing and end of the line
 * Integer.parseint is used to convert String to Integer(Using Askii value) */
