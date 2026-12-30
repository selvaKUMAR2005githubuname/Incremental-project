package com.edutech.progressive.controller;

import java.sql.SQLException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.edutech.progressive.entity.Team;
import com.edutech.progressive.service.impl.TeamServiceImplArraylist;
import com.edutech.progressive.service.impl.TeamServiceImplJpa;

@RestController
@RequestMapping("/team")
public class TeamController {

    @Autowired
    private TeamServiceImplJpa jpaService;

    @Autowired
    private TeamServiceImplArraylist arrayListService;

    // Get all teams using JPA
    @GetMapping
    public List<Team> getAllTeams() throws SQLException {
        return jpaService.getAllTeams();
    }

    // Get team by ID
    @GetMapping("/{teamId}")
    public Team getTeamById(@PathVariable int teamId)
            throws SQLException {
        return jpaService.getTeamById(teamId);
    }

    // Get all teams from ArrayList
    @GetMapping("/fromArrayList")
    public List<Team> getAllTeamsFromArrayList() {
        return arrayListService.getAllTeams();
    }

    // Get sorted teams from ArrayList
    @GetMapping("/fromArrayList/sorted")
    public List<Team> getAllTeamsSortedByNameFromArrayList() {
        return arrayListService.getAllTeamsSortedByName();
    }

    // Add team using JPA
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public int addTeam(@RequestBody Team team)
            throws SQLException {
        return jpaService.addTeam(team);
    }

    // Add team using ArrayList
    @PostMapping("/toArrayList")
    public ResponseEntity<Integer> addTeamToArrayList(
            @RequestBody Team team) {

        int result = arrayListService.addTeam(team);
        return ResponseEntity.status(201).body(result);
    }

    // Update team using JPA
    @PutMapping("/{teamId}")
    public void updateTeam(
            @PathVariable int teamId,
            @RequestBody Team team) throws SQLException {

        team.setTeamId(teamId);
        jpaService.updateTeam(team);
    }

    // Delete team using JPA
    @DeleteMapping("/{teamId}")
    public ResponseEntity<Void> deleteTeam(
            @PathVariable int teamId) throws SQLException {

        jpaService.deleteTeam(teamId);
        return ResponseEntity.noContent().build();
    }
}