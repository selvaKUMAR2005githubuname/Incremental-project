package com.edutech.progressive.controller;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;

@RestController
@RequestMapping("/cricketer")
public class CricketerController {

    @Autowired
    private CricketerService cricketerService;


    @GetMapping
    public ResponseEntity<List<Cricketer>> getAllCricketers()
            throws SQLException {

        List<Cricketer> cricketers =
                cricketerService.getAllCricketers();

        return ResponseEntity.ok(cricketers);
    }

   
    @GetMapping("/{cricketerId}")
    public ResponseEntity<Cricketer> getCricketerById(
            @PathVariable int cricketerId) throws SQLException {

        Cricketer cricketer =
                cricketerService.getCricketerById(cricketerId);

        if (cricketer == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(cricketer);
    }


    @PostMapping
    public ResponseEntity<Cricketer> addCricketer(
            @RequestBody Cricketer cricketer) throws SQLException {

        int id = cricketerService.addCricketer(cricketer);

        cricketer.setCricketerId(id);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cricketer);
    }

   
    @PutMapping("/{cricketerId}")
    public ResponseEntity<Cricketer> updateCricketer(
            @PathVariable int cricketerId,
            @RequestBody Cricketer cricketer) throws SQLException {

        Cricketer existing =
                cricketerService.getCricketerById(cricketerId);

        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

        cricketer.setCricketerId(cricketerId);

        cricketerService.updateCricketer(cricketer);

        return ResponseEntity.ok(cricketer);
    }

   
    @DeleteMapping("/{cricketerId}")
    public ResponseEntity<Void> deleteCricketer(
            @PathVariable int cricketerId) throws SQLException {

        Cricketer existing =
                cricketerService.getCricketerById(cricketerId);

        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

        cricketerService.deleteCricketer(cricketerId);

        return ResponseEntity.noContent().build();
    }

   
    @GetMapping("/cricketer/team/{teamId}")
    public ResponseEntity<List<Cricketer>> getCricketersByTeam(
            @PathVariable int teamId) throws SQLException {

        List<Cricketer> cricketers =
                cricketerService.getCricketersByTeam(teamId);

        return ResponseEntity.ok(cricketers);
    }
}
