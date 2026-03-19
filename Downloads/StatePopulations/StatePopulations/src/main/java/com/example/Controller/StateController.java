package com.example.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Service.StateServices;
import com.example.pojo.State;

@RestController
public class StateController {

	@Autowired
	private StateServices service;

	@GetMapping("/highestatepopulations")

//	public ResponseEntity<State> gethighestPopulations() {
//		return ResponseEntity.ok(service.highestPopulations());
//
//	}

	public State highestatepopulations() {
		return service.highestPopulations();
	}

}
