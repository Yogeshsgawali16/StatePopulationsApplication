package com;
import java.util.ArrayList;
import com.spring.dao.ElectionDAO;
import com.spring.model.Candidate;
import com.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//Use appropriate annotation
@Component
public class ElectionService {

	private ElectionDAO electionDAO;

	//fill the code
	@Autowired
	public ElectionService(ElectionDAO electionDAO) {
	     super();
	     this.electionDAO = electionDAO;
	}

	public Candidate candidateWithMaximumVote() {
		//return null;
		return electionDAO.candidateWithMaximumVote();
	}
	
	public int unpolledVotes() {
		//return 0;
		return electionDAO.unpolledVotes();
	}

	public int totalpolledVotes() {
		//return 0;
		return electionDAO.totalpolledVotes();
	}
	
	public int getTotalVotes() {
		//return 0;
		return electionDAO.getTotalVotes();
	}

	public ArrayList<Candidate> getVoteList() {
		//return null;
		return electionDAO.getVoteList();
	}
	
	public void setElectionDAO(ElectionDAO electionDAO) {
		this.electionDAO = electionDAO;
	}
	public ElectionDAO getElectionDAO() {
		return electionDAO;
	}
}
