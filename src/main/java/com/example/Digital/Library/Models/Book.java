package com.example.Digital.Library.Models;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Book {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String name;
	@Enumerated(EnumType.STRING)
	private Genre genre;
	@Column(nullable = false)
	private Boolean isAvailable; 
	private Date createdOn;
	private Date updatedOn;
	@ManyToOne
	@JoinColumn(name = "studentID", nullable = false)
	private Student student;
	@ManyToOne
	@JoinColumn(name = "authorID", nullable = false)
	private Author author;
	
}
