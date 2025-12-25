package com.example.ofos.services;

import com.example.ofos.models.MenuItem;
import com.example.ofos.models.Order;
import com.example.ofos.models.OrderItem;
import com.example.ofos.utils.IdGenerator;

import java.util.List;

public class OrderService {
	private final DataStore store;
	private final MenuService menuService;
	
	public OrderService(DataStore store, MenuService menuService) {
		this.store = store;
		this.menuService = menuService;
	}
	
	public Order createOrder(String customerName) { //made a method named createOrder
		Order o = new Order (IdGenerator.nextId(), customerName);
		store.getOrders() //retrives the list of existing orders from store
		.add(o);  // adds newly created order to that list.
		store.save();  // write the updated order list to the database
		return o;  //returns the order to the user
	}
	
	public boolean addItemToOrder(int orderId, int menuItemId, int qty) {
		Order order = store.getOrders().stream().filter(o -> o.getId() == orderId).findFirst().orElse(null);
		if (order == null) return false;
		MenuItem mi = menuService.findById(menuItemId);
		if (mi == null) return false;
		order.addItem(new OrderItem(mi, qty));
		store.save();
		return true;
		}
	
	public List<Order> listOrders(){
		return store.getOrders();
	}
	
	public boolean completeOrder(int orderId) {
		Order order = store.getOrders() // find order through group id
				.stream()
				.filter(o -> o.getId() == orderId)
				.findFirst()
				.orElse(null);
		if(order == null) //if no order found
			return false;
		
		order.setCompleted(true);
		store.save();
		return true;
	}
}
