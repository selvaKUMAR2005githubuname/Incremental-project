package com.edutech.progressive.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int teamId;

    private String teamName;
    private String location;
    private String ownerName;
    private int establishmentYear;

    @OneToMany(mappedBy = "team", cascade = CascadeType.MERGE)
    @JsonIgnore
    private List<Cricketer> cricketers;

    @OneToMany(mappedBy = "firstTeam", cascade = CascadeType.MERGE)
    @JsonIgnore
    private List<Match> firstTeamMatches;

    @OneToMany(mappedBy = "secondTeam", cascade = CascadeType.MERGE)
    @JsonIgnore
    private List<Match> secondTeamMatches;

    @OneToMany(mappedBy = "winnerTeam", cascade = CascadeType.MERGE)
    @JsonIgnore
    private List<Match> wonMatches;

    public Team() {
    }

    // Added constructor
    public Team(int teamId, String teamName,
                String location, String ownerName,
                int establishmentYear) {

        this.teamId = teamId;
        this.teamName = teamName;
        this.location = location;
        this.ownerName = ownerName;
        this.establishmentYear = establishmentYear;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getEstablishmentYear() {
        return establishmentYear;
    }

    public void setEstablishmentYear(int establishmentYear) {
        this.establishmentYear = establishmentYear;
    }

    public List<Cricketer> getCricketers() {
        return cricketers;
    }

    public void setCricketers(List<Cricketer> cricketers) {
        this.cricketers = cricketers;
    }

    public List<Match> getFirstTeamMatches() {
        return firstTeamMatches;
    }

    public void setFirstTeamMatches(List<Match> firstTeamMatches) {
        this.firstTeamMatches = firstTeamMatches;
    }

    public List<Match> getSecondTeamMatches() {
        return secondTeamMatches;
    }

    public void setSecondTeamMatches(List<Match> secondTeamMatches) {
        this.secondTeamMatches = secondTeamMatches;
    }

    public List<Match> getWonMatches() {
        return wonMatches;
    }

    public void setWonMatches(List<Match> wonMatches) {
        this.wonMatches = wonMatches;
    }
}