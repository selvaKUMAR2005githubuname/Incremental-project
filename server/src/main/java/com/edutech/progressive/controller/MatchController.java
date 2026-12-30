package com.edutech.progressive.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.entity.Match;
import com.edutech.progressive.service.MatchService;

@RestController
@RequestMapping("/match")
public class MatchController {

    @Autowired
    private MatchService matchService;

    
    @GetMapping
    public ResponseEntity<List<Match>> getAllMatches() {

        try {
            return ResponseEntity.ok(
                    matchService.getAllMatches());

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @GetMapping("/{matchId}")
    public ResponseEntity<Match> getMatchById(
            @PathVariable int matchId) {

        try {
            Match match = matchService.getMatchById(matchId);

            if (match == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(match);

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

 
    @PostMapping
    public ResponseEntity<Integer> addMatch(
            @RequestBody Match match) {

        try {
            int matchId = matchService.addMatch(match);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(matchId);

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    
    @PutMapping("/{matchId}")
    public ResponseEntity<Void> updateMatch(
            @PathVariable int matchId,
            @RequestBody Match match) {

        try {
            Match existing = matchService.getMatchById(matchId);

            if (existing == null) {
                return ResponseEntity.notFound().build();
            }

            match.setMatchId(matchId);

            matchService.updateMatch(match);

            return ResponseEntity.ok().build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

   
    @DeleteMapping("/{matchId}")
    public ResponseEntity<Void> deleteMatch(
            @PathVariable int matchId) {

        try {
            Match existing = matchService.getMatchById(matchId);

            if (existing == null) {
                return ResponseEntity.notFound().build();
            }

            matchService.deleteMatch(matchId);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

   
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Match>> getMatchesByStatus(
            @PathVariable String status) {

        try {
            return ResponseEntity.ok(
                    matchService.getAllMatchesByStatus(status));

        } catch (Exception e) {
            return ResponseEntity.status(
                    HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}