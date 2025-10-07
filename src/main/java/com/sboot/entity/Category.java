package com.sboot.entity;

import java.io.*;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;

@NamedQuery(name = "Category.getAllCategory", query = "select c from Category c where c.id in(select p.category.categoryId from Product p where p.status='true')")

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Table(name = "Category")
public class Category implements Serializable {

	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "category_seq")
    @SequenceGenerator(name = "category_seq", sequenceName = "category_seq", allocationSize = 1)
	@Column(name = "CATEGORYID")
	private Integer categoryId;
	
	@Column(name = "CATEGORYNAME")
	private String categoryName;
	
	
	@OneToMany(mappedBy="category",cascade= CascadeType.ALL,orphanRemoval=true)
	@JsonManagedReference
	private List<Product> product;
	
	public Category() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Category(Integer categoryId, String categoryName) {
		super();
		this.categoryId = categoryId;
		this.categoryName = categoryName;
	}


	public Integer getCategoryId() {
		return categoryId;
	}
	public void setCategoryId(Integer categoryId) {
		this.categoryId = categoryId;
	}


	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	
}
