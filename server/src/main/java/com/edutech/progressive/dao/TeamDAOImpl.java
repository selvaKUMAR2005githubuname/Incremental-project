package com.edutech.progressive.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.edutech.progressive.config.DatabaseConnectionManager;
import com.edutech.progressive.entity.Team;

public class TeamDAOImpl implements TeamDAO {

    @Override
    public int addTeam(Team team) throws SQLException {

        String sql = "INSERT INTO team "
                + "(teamName, location, ownerName, establishmentYear) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, team.getTeamName());
            ps.setString(2, team.getLocation());
            ps.setString(3, team.getOwnerName());
            ps.setInt(4, team.getEstablishmentYear());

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
    public Team getTeamById(int teamId) throws SQLException {

        String sql = "SELECT * FROM team WHERE teamId = ?";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, teamId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Team(
                            rs.getInt("teamId"),
                            rs.getString("teamName"),
                            rs.getString("location"),
                            rs.getString("ownerName"),
                            rs.getInt("establishmentYear")
                    );
                }
            }
        }

        return null;
    }

    @Override
    public void updateTeam(Team team) throws SQLException {

        String sql = "UPDATE team SET "
                + "teamName = ?, location = ?, "
                + "ownerName = ?, establishmentYear = ? "
                + "WHERE teamId = ?";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, team.getTeamName());
            ps.setString(2, team.getLocation());
            ps.setString(3, team.getOwnerName());
            ps.setInt(4, team.getEstablishmentYear());
            ps.setInt(5, team.getTeamId());

            ps.executeUpdate();
        }
    }

    @Override
    public void deleteTeam(int teamId) throws SQLException {

        String sql = "DELETE FROM team WHERE teamId = ?";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, teamId);

            ps.executeUpdate();
        }
    }

    @Override
    public List<Team> getAllTeams() throws SQLException {

        List<Team> teams = new ArrayList<>();

        String sql = "SELECT * FROM team";

        try (Connection con = DatabaseConnectionManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Team team = new Team(
                        rs.getInt("teamId"),
                        rs.getString("teamName"),
                        rs.getString("location"),
                        rs.getString("ownerName"),
                        rs.getInt("establishmentYear")
                );

                teams.add(team);
            }
        }

        return teams;
    }
}