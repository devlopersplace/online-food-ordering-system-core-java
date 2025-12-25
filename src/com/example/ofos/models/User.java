/*things to implement: username, role*/

package com.example.ofos.models;

import java.io.Serializable;

public class User implements Serializable {
	private static final long serialVersionUID = 1L;
	private final String userName;
	private final String role;
	
	public User(String userName, String role) {
		this.userName = userName;
		this.role = role;
	}
	
	public String getuserName() {
		return userName;
	}
	public String getrole() {
		return role;
	}
	@Override
	public String toString() {
		return userName + " (" + role + ")";
	}
}
