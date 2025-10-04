package com.bookingCab.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;

import lombok.NoArgsConstructor;
import lombok.ToString;


@NoArgsConstructor
@AllArgsConstructor

@ToString

//@Table(name="bookingform")

@Entity
public class BookingForm {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;

	
	
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDes() {
		return des;
	}

	public void setDes(String des) {
		this.des = des;
	}

	public LocalTime getTime() {
		return time;
	}

	public void setTime(LocalTime time) {
		this.time = time;
	}

	public LocalDate getDate() {
		return date;
	}

	public void setDate(LocalDate date) {
		this.date = date;
	}

	public String getComfort() {
		return comfort;
	}

	public void setComfort(String comfort) {
		this.comfort = comfort;
	}

	public int getAdult() {
		return adult;
	}

	public void setAdult(int adult) {
		this.adult = adult;
	}

	public int getChildren() {
		return children;
	}

	public void setChildren(int children) {
		this.children = children;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@NotEmpty(message="name cant be empty")
	@NotBlank(message="name cant be blank")
	@Pattern(regexp="^[A-Za-z]+$",message="name must contain only alphabet")
	@Column(length = 30)
	private String name;
	
	@NotEmpty(message="from cant be empty")
	@NotBlank(message="source cant be blank")
	@Column(length = 100)
	private String source;
	
	@NotEmpty(message="email cant be empty")
	@NotBlank(message="email cant be blank")
	@Column(length = 30)
	private String email;
	
	@NotEmpty(message="to cant be empty")
	@NotBlank(message="destination cant be blank")
	@Column(length = 300)
	private String des;
	
	@NotNull(message="time cant be empty")
	private LocalTime time;
	
	@NotNull(message="date cant be empty")
	private LocalDate date;
	
	@NotEmpty(message="cant be empty")
	@Column(length = 30)
	private String comfort;
	
	@Min(value=1)
	@Max(value=3)
	private int adult;
	
	@Max(value=3)
	private int children;
	
	@NotEmpty(message="message cant be empty")
	@Column(length = 300)
	private String message;
}
