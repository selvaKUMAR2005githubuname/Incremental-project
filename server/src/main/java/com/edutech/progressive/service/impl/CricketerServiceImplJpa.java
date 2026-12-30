package com.edutech.progressive.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.exception.TeamCricketerLimitExceededException;
import com.edutech.progressive.exception.TeamDoesNotExistException;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.repository.TeamRepository;
import com.edutech.progressive.service.CricketerService;

@Service
public class CricketerServiceImplJpa implements CricketerService {

    private final CricketerRepository cricketerRepository;

    private TeamRepository teamRepository;

    @Autowired
    public CricketerServiceImplJpa(
            CricketerRepository cricketerRepository,
            TeamRepository teamRepository) {

        this.cricketerRepository = cricketerRepository;
        this.teamRepository = teamRepository;
    }

    public CricketerServiceImplJpa(
            CricketerRepository cricketerRepository) {

        this.cricketerRepository = cricketerRepository;
    }

    @Override
    public List<Cricketer> getAllCricketers() {
        return cricketerRepository.findAll();
    }

    @Override
    public int addCricketer(Cricketer cricketer) {

        int teamId = cricketer.getTeam().getTeamId();

        if (teamRepository != null &&
                teamRepository.findByTeamId(teamId) == null) {

            throw new TeamDoesNotExistException(
                    "Team not found with ID: " + teamId);
        }

        if (teamRepository == null &&
                !cricketerRepository.existsById(cricketer.getCricketerId())) {
            // Team validation requires TeamRepository.
        }

        long count = cricketerRepository.countByTeam_TeamId(teamId);

        if (count >= 11) {
            throw new TeamCricketerLimitExceededException(
                    "Team already has maximum 11 cricketers");
        }

        Cricketer saved = cricketerRepository.save(cricketer);

        return saved.getCricketerId();
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience() {
        return cricketerRepository.findAll(
                Sort.by(Sort.Direction.ASC, "experience"));
    }

    @Override
    public void updateCricketer(Cricketer cricketer) {

        Cricketer existing = cricketerRepository
                .findByCricketerId(cricketer.getCricketerId());

        if (existing == null) {
            throw new RuntimeException("Cricketer not found");
        }

        int newTeamId = cricketer.getTeam().getTeamId();
        int oldTeamId = existing.getTeam().getTeamId();

        if (teamRepository != null &&
                teamRepository.findByTeamId(newTeamId) == null) {

            throw new TeamDoesNotExistException(
                    "Team not found with ID: " + newTeamId);
        }

        if (newTeamId != oldTeamId) {

            long count = cricketerRepository
                    .countByTeam_TeamId(newTeamId);

            if (count >= 11) {
                throw new TeamCricketerLimitExceededException(
                        "Team already has maximum 11 cricketers");
            }
        }

        cricketerRepository.save(cricketer);
    }

    @Override
    public void deleteCricketer(int cricketerId) {
        cricketerRepository.deleteById(cricketerId);
    }

    @Override
    public Cricketer getCricketerById(int cricketerId) {
        return cricketerRepository.findByCricketerId(cricketerId);
    }

    @Override
    public List<Cricketer> getCricketersByTeam(int teamId) {
        return cricketerRepository.findByTeam_TeamId(teamId);
    }
}