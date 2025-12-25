//-> this arrow is called Lambda

package com.example.ofos.services;

import com.example.ofos.models.MenuItem;
import com.example.ofos.utils.IdGenerator;

import java.util.List;

public class MenuService {
	private final DataStore store;
	
	public MenuService(DataStore store) {
		this.store = store;
	}
	public MenuItem addItem(String name, double price, String category) {
		int id = IdGenerator.nextId();
		MenuItem m = new MenuItem(id,name,price,category);
		store.getMenu().add(m);
		store.save();
		return m;
	}
	public boolean removeItem(int id) {
		
		/* 1. Tell the list to remove the item if the ID matches
	     2. The method returns 'true' if it actually found and removed something*/
		boolean wasRemoved = store.getMenu()
				.removeIf(m -> m.getId() == id);
	    if (wasRemoved) {
	        store.save();
		}
		return wasRemoved;
	}
	public List<MenuItem> listAll(){ //it list's all the menu in the item
		return store.getMenu();
	}
	public MenuItem findById(int id) {  //It helps in finding a item from the menu using it's id.
		return store.getMenu()
				.stream()  //converted the list into stream so that it can use functional operations i.e.,
				//[map() -> transform elements,filter() select elements,sorted() sort elements ,collect() gather results back into collection].
				//as it supports sequential and parallel processing and makes code more concise and redable.
				.filter(m -> m.getId() == id)
				.findFirst() //look at the filtered stream and pick the first item that matches
				.orElse(null); // if no item matches return null
	}
}
