package com.voting.votingapp.services;


import com.voting.votingapp.Repository.PollRepository;
import com.voting.votingapp.model.OptionVote;
import com.voting.votingapp.model.Poll;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PollServices {

    public List<Poll> getAllPolls;
    private PollRepository pollRepository;

    public PollServices(PollRepository pollRepository) {
        this.pollRepository = pollRepository;
    }

    public Poll createPoll(Poll poll) {
        return pollRepository.save(poll);
    }

    public List<Poll> getAllPolls(){
        return pollRepository.findAll();
    }

    public Optional<Poll> getPollById(Long id) {
        return pollRepository.findById(id);
    }

    public void vote(Long pollId, int optionIndex) {
        //Get Entire Poll
        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new RuntimeException("Poll not found"));
        //Get all the Options
        List<OptionVote> options =  poll.getOptions();
        //if index of vote is not valid show error
        if(optionIndex < 0 || optionIndex >= options.size()){
            throw new IllegalArgumentException("Invalid option index");
        }
        //Get Selected option
        OptionVote selectedOption = options.get(optionIndex);
        //increment of selected vote
        selectedOption.setVoteCount(selectedOption.getVoteCount()+1);
        //Save incremented vote option into the database
        pollRepository.save(poll);
    }
}
