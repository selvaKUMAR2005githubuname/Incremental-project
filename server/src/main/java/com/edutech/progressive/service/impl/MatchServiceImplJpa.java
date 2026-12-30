package com.edutech.progressive.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Match;
import com.edutech.progressive.exception.NoMatchesFoundException;
import com.edutech.progressive.repository.MatchRepository;
import com.edutech.progressive.service.MatchService;

@Service
public class MatchServiceImplJpa implements MatchService {

    private final MatchRepository matchRepository;

    @Autowired
    public MatchServiceImplJpa(MatchRepository matchRepository) {
        this.matchRepository = matchRepository;
    }

    @Override
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    @Override
    public Match getMatchById(int matchId) {
        return matchRepository.findById(matchId).orElse(null);
    }

    @Override
    public int addMatch(Match match) {
        Match savedMatch = matchRepository.save(match);
        return savedMatch.getMatchId();
    }

    @Override
    public void updateMatch(Match match) {
        matchRepository.save(match);
    }

    @Override
    public void deleteMatch(int matchId) {
        matchRepository.deleteById(matchId);
    }

    @Override
    public List<Match> getAllMatchesByStatus(String status) {

        List<Match> matches = matchRepository.findAllByStatus(status);

        if (matches.isEmpty()) {
            throw new NoMatchesFoundException(
                    "No matches found with status: " + status
            );
        }

        return matches;
    }
}