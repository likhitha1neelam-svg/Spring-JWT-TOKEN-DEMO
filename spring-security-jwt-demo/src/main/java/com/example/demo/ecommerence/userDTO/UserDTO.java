package com.example.demo.ecommerence.userDTO;

import com.example.demo.ecommerence_enum.Role;

public class UserDTO {
	
	
	private String userNamee;
	private String password;
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	private Role role;
	
	public String getUserNamee() {
		return userNamee;
	}
	public void setUserNamee(String userNamee) {
		this.userNamee = userNamee;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	

}
