package com.example.demo.ecommerence.userentity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import com.example.demo.ecommerence_enum.Role;

import jakarta.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {

	@Id
	@GeneratedValue (strategy= GenerationType.IDENTITY)
	 
	private Long Id;
	private String userNamee;
	private String password;
	@Enumerated(EnumType.STRING)
	private Role role;
	public Long getId() {
		return Id;
	}
	public void setId(Long id) {
		Id = id;
	}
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
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	
	
	
}
