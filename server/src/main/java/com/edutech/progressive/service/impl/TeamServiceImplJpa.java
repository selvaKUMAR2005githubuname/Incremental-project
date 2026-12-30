package com.edutech.progressive.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.edutech.progressive.entity.Team;
import com.edutech.progressive.exception.TeamAlreadyExistsException;
import com.edutech.progressive.exception.TeamDoesNotExistException;
import com.edutech.progressive.repository.CricketerRepository;
import com.edutech.progressive.repository.TeamRepository;
import com.edutech.progressive.service.TeamService;

@Service
public class TeamServiceImplJpa implements TeamService {

    private final TeamRepository teamRepository;

    private CricketerRepository cricketerRepository;

    public TeamServiceImplJpa(TeamRepository teamRepository) {
        this.teamRepository = teamRepository;
    }

    @Autowired
    public TeamServiceImplJpa(
            TeamRepository teamRepository,
            CricketerRepository cricketerRepository) {

        this.teamRepository = teamRepository;
        this.cricketerRepository = cricketerRepository;
    }

    @Override
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    @Override
    public int addTeam(Team team) {

        Team existing = teamRepository.findByTeamName(
                team.getTeamName());

        if (existing != null) {
            throw new TeamAlreadyExistsException(
                    "Team already exists: " + team.getTeamName());
        }

        Team savedTeam = teamRepository.save(team);

        return savedTeam.getTeamId();
    }

    @Override
    public List<Team> getAllTeamsSortedByName() {

        return teamRepository.findAll(
                Sort.by(Sort.Direction.ASC, "teamName"));
    }

    @Override
    public Team getTeamById(int teamId) {

        Team team = teamRepository.findById(teamId).orElseThrow(()->(new TeamDoesNotExistException(
                    "Team not found with ID: " + teamId)));

        return team;
    }

    @Override
    public void updateTeam(Team team) {

        Team existing = getTeamById(team.getTeamId());

        Team duplicate = teamRepository.findByTeamName(
                team.getTeamName());

        if (duplicate != null
                && duplicate.getTeamId() != existing.getTeamId()) {

            throw new TeamAlreadyExistsException(
                    "Team name already exists: " + team.getTeamName());
        }

        teamRepository.save(team);
    }

    @Override
    @Transactional
    public void deleteTeam(int teamId) {

        Team team = getTeamById(teamId);

        if (cricketerRepository != null) {
            cricketerRepository.deleteByTeamId(teamId);
        }

        teamRepository.delete(team);
    }
}