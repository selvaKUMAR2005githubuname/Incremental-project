package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Match;
import com.edutech.progressive.entity.Team;

public class MatchDAOImpl implements MatchDAO {

    @Override
    public int addMatch(Match match) throws SQLException {

        String sql = "INSERT INTO matches "
                + "(firstTeamId, secondTeamId, matchDate, venue, "
                + "result, status, winnerTeamId) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, match.getFirstTeam().getTeamId());
            ps.setInt(2, match.getSecondTeam().getTeamId());

            ps.setDate(3, new java.sql.Date(
                    match.getMatchDate().getTime()));

            ps.setString(4, match.getVenue());
            ps.setString(5, match.getResult());
            ps.setString(6, match.getStatus());

            if (match.getWinnerTeam() != null) {
                ps.setInt(7, match.getWinnerTeam().getTeamId());
            } else {
                ps.setNull(7, java.sql.Types.INTEGER);
            }

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return -1;
    }

    @Override
    public Match getMatchById(int matchId) throws SQLException {

        String sql = "SELECT * FROM matches WHERE matchId = ?";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, matchId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapMatch(rs);
                }
            }
        }

        return null;
    }

    @Override
    public void updateMatch(Match match) throws SQLException {

        String sql = "UPDATE matches SET firstTeamId = ?, "
                + "secondTeamId = ?, matchDate = ?, venue = ?, "
                + "result = ?, status = ?, winnerTeamId = ? "
                + "WHERE matchId = ?";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, match.getFirstTeam().getTeamId());
            ps.setInt(2, match.getSecondTeam().getTeamId());

            ps.setDate(3, new java.sql.Date(
                    match.getMatchDate().getTime()));

            ps.setString(4, match.getVenue());
            ps.setString(5, match.getResult());
            ps.setString(6, match.getStatus());

            if (match.getWinnerTeam() != null) {
                ps.setInt(7, match.getWinnerTeam().getTeamId());
            } else {
                ps.setNull(7, java.sql.Types.INTEGER);
            }

            ps.setInt(8, match.getMatchId());

            ps.executeUpdate();
        }
    }

    @Override
    public void deleteMatch(int matchId) throws SQLException {

        String sql = "DELETE FROM matches WHERE matchId = ?";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, matchId);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Match> getAllMatches() throws SQLException {

        List<Match> matches = new ArrayList<>();

        String sql = "SELECT * FROM matches";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                matches.add(mapMatch(rs));
            }
        }

        return matches;
    }

    private Match mapMatch(ResultSet rs) throws SQLException {

        Match match = new Match();

        match.setMatchId(rs.getInt("matchId"));

        Team firstTeam = new Team();
        firstTeam.setTeamId(rs.getInt("firstTeamId"));
        match.setFirstTeam(firstTeam);

        Team secondTeam = new Team();
        secondTeam.setTeamId(rs.getInt("secondTeamId"));
        match.setSecondTeam(secondTeam);

        match.setMatchDate(rs.getDate("matchDate"));
        match.setVenue(rs.getString("venue"));
        match.setResult(rs.getString("result"));
        match.setStatus(rs.getString("status"));

        int winnerTeamId = rs.getInt("winnerTeamId");

        if (!rs.wasNull()) {
            Team winnerTeam = new Team();
            winnerTeam.setTeamId(winnerTeamId);
            match.setWinnerTeam(winnerTeam);
        }

        return match;
    }
}