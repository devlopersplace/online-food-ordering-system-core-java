package com.example.ofos.services;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import com.example.ofos.models.MenuItem;
import com.example.ofos.models.Order;

public class DataStore implements Serializable {
	private static final long serialVersionUID = 1L;
	private List<MenuItem> menu = new ArrayList<>();
	private List<Order> orders = new ArrayList<>();
	
	//file path
	private static final String PATH = "data/datastore.bin";
	
	public List<MenuItem> getMenu(){
		return menu;
	}
	public List<Order> getOrders(){
		return orders;
	}
	
	public void save() {
		try {
			File dir = new File("data"); //files can be stored in a folder named data
			if(!dir.exists()) //checks if folder is present or not 
				dir.mkdirs(); // if it doesn't then it quickly makes one.
			
			/*FileOutputStream: This opens a "pipe" or a "tube" from your program to a file on the disk (at the PATH).
			 * 
			 * ObjectOutputStream: This is like a high-tech shrink-wrap machine. It takes your complicated Java object 
			 * (with all its lists, numbers, and names) and squishes it down into a long stream of 1s and 0s (binary) that can travel through that tube.
			 * */
			try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PATH))){
					oos.writeObject(this);
				}
			}
			catch(IOException e) {
				System.err.println("Failed to save datastore: " + e.getMessage());
			}
		}
	public static DataStore load() {
		File f =new File(PATH);
		if(!f.exists())
			return new DataStore();
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(PATH))){
			Object obj = ois.readObject();
			if(obj instanceof DataStore)
				return(DataStore) obj;
		} catch (Exception e) {
			System.err.println("Failed to load datastore, starting new: " + e.getMessage());
		}
	return new DataStore();
	}
	}