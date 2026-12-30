 
package com.edutech.progressive.service.impl;
 
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
 
import org.springframework.stereotype.Service;
 
import com.edutech.progressive.entity.Team;
 
@Service
public class TeamServiceImplArraylist {
 
    private static List<Team> teams = new ArrayList<>();
 
    public List<Team> getAllTeams() {
        return teams;
    }
 
    public int addTeam(Team team) {
        teams.add(team);
        return team.getTeamId();
    }
 
    public List<Team> getAllTeamsSortedByName() {
        List<Team> sortedTeams = new ArrayList<>(teams);
        teams.sort(Comparator.comparing(Team::getTeamName));
        return sortedTeams;
    }
 
    public void emptyArrayList() {
        teams.clear();
    }
}