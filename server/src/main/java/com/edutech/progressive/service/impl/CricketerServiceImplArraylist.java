package com.edutech.progressive.service.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import com.edutech.progressive.entity.Cricketer;
import com.edutech.progressive.service.CricketerService;

public class CricketerServiceImplArraylist implements CricketerService {

    private static final List<Cricketer> cricketers = new ArrayList<>();

    private static final AtomicInteger idGenerator =
            new AtomicInteger(1);

    @Override
    public int addCricketer(Cricketer cricketer) {

        if (cricketer == null) {
            return -1;
        }

        if (cricketer.getCricketerId() <= 0) {
            cricketer.setCricketerId(idGenerator.getAndIncrement());
        }

        cricketers.add(cricketer);

        return cricketer.getCricketerId();
    }

    @Override
    public List<Cricketer> getAllCricketers() {

        return new ArrayList<>(cricketers);
    }

    @Override
    public Cricketer getCricketerById(int cricketerId) {

        for (Cricketer cricketer : cricketers) {

            if (cricketer.getCricketerId() == cricketerId) {
                return cricketer;
            }
        }

        return null;
    }

    @Override
    public void updateCricketer(Cricketer updatedCricketer) {

        if (updatedCricketer == null) {
            return;
        }

        for (int i = 0; i < cricketers.size(); i++) {

            Cricketer existing = cricketers.get(i);

            if (existing.getCricketerId()
                    == updatedCricketer.getCricketerId()) {

                cricketers.set(i, updatedCricketer);
                return;
            }
        }
    }

    @Override
    public void deleteCricketer(int cricketerId) {

        cricketers.removeIf(
                cricketer ->
                        cricketer.getCricketerId() == cricketerId
        );
    }

    @Override
    public List<Cricketer> getCricketersByTeam(int teamId) {

        return cricketers.stream()
                .filter(cricketer ->
                        cricketer.getTeam() != null
                        && cricketer.getTeam().getTeamId() == teamId)
                .collect(Collectors.toList());
    }

    @Override
    public List<Cricketer> getAllCricketersSortedByExperience() {

        return cricketers.stream()
                .sorted(Comparator.comparingInt(
                        Cricketer::getExperience))
                .collect(Collectors.toList());
    }

    public void emptyArrayList() {
        cricketers.clear();
        idGenerator.set(1);
    }
}