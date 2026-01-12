package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Movie {
	@Id
private int id;
private String title;
private String genre;
private double rating;
private boolean watched;
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getTitle() {
	return title;
}
public void setTitle(String title) {
	this.title = title;
}
public String getGenre() {
	return genre;
}
public void setGenre(String genre) {
	this.genre = genre;
}
public double getRating() {
	return rating;
}
public void setRating(double rating) {
	this.rating = rating;
}
public boolean isWatched() {
	return watched;
}
public void setWatched(boolean watched) {
	this.watched = watched;
}
public Movie(int id, String title, String genre, double rating, boolean watched) {
	super();
	this.id = id;
	this.title = title;
	this.genre = genre;
	this.rating = rating;
	this.watched = watched;
}
public Movie() {
	super();
	// TODO Auto-generated constructor stub
}

}
