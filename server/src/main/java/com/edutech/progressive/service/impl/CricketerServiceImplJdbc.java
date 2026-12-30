package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import com.edutech.progressive.dao.CricketerDAO;
import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;

public class CricketerServiceImplJdbc implements CricketerService {

    private final CricketerDAO cricketerDAO;

    public CricketerServiceImplJdbc(CricketerDAO cricketerDAO) {
        this.cricketerDAO = cricketerDAO;
    }

    @Override
    public List<Cricketer> getAllCricketers() throws SQLException {
        return cricketerDAO.getAllCricketers();
    }

    @Override
    public int addCricketer(Cricketer cricketer) throws SQLException {

        int id = cricketerDAO.addCricketer(cricketer);

        cricketer.setCricketerId(id);

        return id;
    }

    @Override
    public Cricketer getCricketerById(int cricketerId)
            throws SQLException {

        return cricketerDAO.getCricketerById(cricketerId);
    }

    @Override
    public void updateCricketer(Cricketer cricketer)
            throws SQLException {

        cricketerDAO.updateCricketer(cricketer);
    }

    @Override
    public void deleteCricketer(int cricketerId)
            throws SQLException {

        cricketerDAO.deleteCricketer(cricketerId);
    }

    @Override
    public List<Cricketer> getCricketersByTeam(int teamId)
            throws SQLException {

        List<Cricketer> cricketers =
                cricketerDAO.getAllCricketers();

        return cricketers.stream()
                .filter(cricketer ->
                        cricketer.getTeam() != null
                        && cricketer.getTeam().getTeamId() == teamId)
                .collect(Collectors.toList());
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience()
            throws SQLException {

        List<Cricketer> cricketers =
                cricketerDAO.getAllCricketers();

        cricketers.sort(
                Comparator.comparingInt(Cricketer::getExperience)
        );

        return cricketers;
    }
}