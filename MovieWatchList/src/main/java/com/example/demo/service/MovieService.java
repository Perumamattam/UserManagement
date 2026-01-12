package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.example.demo.model.Movie;
import com.example.demo.repository.MovieRepository;

@Service
public class MovieService {
	@Autowired
 MovieRepository repo;
	public Movie savemovie(Movie m) {
		return repo.save(m);
	}
	public List<Movie> getall(){
		return repo.findAll();
		
	}
	public Movie getById(int id) {
		return repo.findById(id).orElse(null);
	}
	public void deleteRow(int id) {
		repo.deleteById(id);
		
	}
	
	
}
