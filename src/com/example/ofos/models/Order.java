/*Things to implement: id,customerName, createdAt, items(Array list), completed*/

package com.example.ofos.models;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Order implements Serializable {
	private static final long serialVersionUID = 1L;
	private final int id;
	private final String customerName;
	private final LocalDateTime createdAt;
	//private list<String> item = new ArrayList<>();
	/*Other alternates:
	 * Arrays.asList() to create a fixed-size array.cannot add or remove elements only modifying existing ones is possible
	 * List.of() immutable list i.e., unmodifiable list. (Introduced in java 9+) 
	 * create immutable source --> Mutable List:
	 * List<Integer> mutableNumbers = new ArrayList<>(List.of(1, 2, 3));
*/
	private List<OrderItem> items = new ArrayList<>();
	private boolean completed = false;
	
	public Order(int id, String customerName) {
		this.id = id;
		this.customerName = customerName;
		this.createdAt = LocalDateTime.now();
	}
	
	public int getId() {
		return id;
	}
	public String getCustomerName() {
		return customerName;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public List<OrderItem> getItem() {
		return items;
	}
	public boolean isCompleted() {
		return completed;
	}
	public void addItem(OrderItem item) {
		items.add(item);
	}
	public void setCompleted(boolean completed) {
		this.completed = completed; 
	}
	public double getTotalAmount() {
		return items.stream().mapToDouble(OrderItem::getTotal).sum();
		}
	
	@Override
	/*.append is used to add the next values to the Object in this case while we
	 *  create a StringBuilder we actually create a single object so before storing it directly
	 *  to the object it stores it in a buffer by default it holds upto 16 character space.*/
	public String toString() {
	    StringBuilder sb = new StringBuilder();
	    
	    // 1. Header
	    sb.append(String.format("Order #%d for %s — %s%n", id, customerName, createdAt));
	    
	    // 2. Optimized Loop (Chained Appends)
	    for (OrderItem it : items) {
	        sb.append("  ")
	          .append(it)
	          .append(System.lineSeparator());
	    }
	    
	    // 3. Footer
	    sb.append(String.format("Total: ₹%.2f | %s%n", getTotalAmount(), completed ? "Completed" : "Pending"));
	    
	    return sb.toString();
	}
}


