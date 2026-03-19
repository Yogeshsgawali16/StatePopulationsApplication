package com;

import com.spring.model.Candidate;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//Use appropriate annotation
@Component
public class ElectionDAO {

	//Use appropriate annotation to inject the voteList from ApplicationConfig
	@Autowired
	private ArrayList<Candidate> voteList;
	//new ArrayList<Candidate>();

	public Candidate candidateWithMaximumVote() {
	//fill the code
	int max = 0;
	Candidate withMaxVote = null;
	for(Candidate candidate : voteList)

	{
		if(candidate.getNumberOfVotes() > max)
		{
			withMaxVote = candidate;
			max = candidate.getNumberOfVotes();
		}
	}
	//return null;
	return withMaxVote;
    }

    public int getTotalVotes() {
	//return 0;
	return Candidate.getTotalVotes();
	}

	public int unpolledVotes() {
		//fill the code
		//return 0;
		return getTotalVotes() - totalpolledVotes();
	}
	
	public int totalpolledVotes() {
		
		//fill the code
		
		int total = 0;
		for(Candidate candidate : voteList)
		{
			total += candidate.getNumberOfVotes();
		}
			//return 0;
		return total;
	}
public ElectionDAO() { }

public ArrayList<Candidate> getVoteList() {
	return voteList;
}
public void setVoteList(ArrayList<Candidate> voteList) {
	this.voteList = voteList;
}
}