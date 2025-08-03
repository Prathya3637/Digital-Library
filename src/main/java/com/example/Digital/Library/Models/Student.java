package com.example.Digital.Library.Models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	@Column(unique = true, nullable = false)
	private String email;
	@Enumerated(EnumType.STRING)
	private Department department;
	private String address;
	private Date createdOn;
	private Date updatedOn;
	@OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
	private List<Book> booksOwnedByStudent = new ArrayList<Book>();
	
}
