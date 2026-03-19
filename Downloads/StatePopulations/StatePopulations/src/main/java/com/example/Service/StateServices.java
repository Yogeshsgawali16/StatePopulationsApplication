package com.example.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import com.example.pojo.State;
import com.example.repo.stateRepo;

@Service
public class StateServices {

	@Autowired
	private stateRepo repo;

	public State highestPopulations() {

		List<State> l1 = repo.findAll();
		System.out.println(l1);

		return l1.stream().max(Comparator.comparing(State::getPopulations))
				.orElseThrow();

	}

}
