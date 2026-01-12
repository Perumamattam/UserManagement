package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Movie;

import com.example.demo.service.MovieService;

@RestController
@RequestMapping("/movie")
public class MovieController {
	@Autowired
MovieService service;
	@PostMapping
	public Movie addmovies(@RequestBody Movie m) {
		return service.savemovie(m);
		
	}
	@GetMapping
	public List<Movie> getAll() {
		return service.getall();
		
	}
	@GetMapping("/{id}")
	public Movie getMovieById(@PathVariable int id) {
		return service.getById(id);
		
	}
	@DeleteMapping("/{id}")
	public String delete(@PathVariable int id) {
		 service.deleteRow(id);
		 return "Deleted Successfully";
	}
	@PutMapping("/{id}")
	public Movie update(@PathVariable int id,@RequestBody Movie m) {
		m.setId(id);
		return service.savemovie(m);
	}
}
