package com.csp.cod.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.csp.cod.entity.Student;
import com.csp.cod.repository.StudentRepository;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class StudentController {

	@Autowired
	private StudentRepository repo;

	// CREATE
	@PostMapping
	public Student add(@RequestBody Student s) {
		return repo.save(s);
	}

	// READ ALL
	@GetMapping
	public List<Student> getAll() {
		return repo.findAll();
	}

	// READ ONE (Required for update form)
	@GetMapping("/{id}")
	public Student getOne(@PathVariable int id) {
		return repo.findById(id).orElse(null);
	}

	// UPDATE
	@PutMapping("/{id}")
	public Student update(@PathVariable int id, @RequestBody Student updated) {
		Student s = repo.findById(id).orElse(null);
		if (s != null) {
			s.setName(updated.getName());
			s.setEmail(updated.getEmail());
			s.setPhone(updated.getPhone());
			s.setCourse(updated.getCourse());
			s.setAge(updated.getAge());
			s.setGender(updated.getGender());
			s.setAddress(updated.getAddress());
			return repo.save(s);
		}
		return null;
	}

	// DELETE
	@DeleteMapping("/{id}")
	public String delete(@PathVariable int id) {
		repo.deleteById(id);
		return "Student deleted with ID " + id;
	}
}
