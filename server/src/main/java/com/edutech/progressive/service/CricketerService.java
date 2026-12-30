package com.edutech.progressive.service;

import java.sql.SQLException;
import java.util.List;

import com.edutech.progressive.entity.Cricketer;

public interface CricketerService {

    List<Cricketer> getAllCricketers() throws SQLException;
    Cricketer getCricketerById(int cricketerId) throws SQLException;
    int addCricketer(Cricketer cricketer) throws SQLException;
    void updateCricketer(Cricketer cricketer) throws SQLException;
    void deleteCricketer(int cricketerId) throws SQLException;
    List<Cricketer> getCricketersByTeam(int teamId) throws SQLException;
    List<Cricketer> getAllCricketersSortedByExperience()throws SQLException;
}
