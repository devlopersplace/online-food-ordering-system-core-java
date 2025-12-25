package com.example.ofos.utils;

public class IdGenerator {
	private static int counter = 1000; // think of counter as Number machine it starts at 1000 so the first
	// id will be 1000 static means there's only ONE machine shared by everyone,not one per person.
	
	
	public static synchronized int nextId() { //here public means anyone can ask for a new ID. 
		// Static means you don't need to make an object you just call IdGenerator.nextId().
		//Imagine a queue to buy movie tickets so one person at a time can get a ticket and nobody gets the same seat numbers accidently.
		return counter++;
	}
}
//

//import java.util.UUID;
//
////UUID stands for Universally Unique Identifier.
//// it's a 128 bit value that's practically guranteed to be unique across all machines and times
//
//public class IdGenerator {
//    // Generate a new unique ID as a String
//    public static String nextId() {
//        return UUID.randomUUID() //creates a brand new unique id
//        		.toString(); // makes it readable
//    }
//}
