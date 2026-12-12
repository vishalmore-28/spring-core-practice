package com.NIT.LabTask6.model;

import com.NIT.LabTask6.validation.CollectionValidator;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Vector;

public class GamingTournament {

    private ArrayList<String> players;
    private List<String> gameModes;
    private LinkedHashSet<String> teams;
    private Vector<String> prizes;
    private Map<String, String> teamScores;

    public ArrayList<String> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<String> players) {
        this.players = new ArrayList<>(CollectionValidator.requireNonEmptyList(players, "players"));
    }

    public List<String> getGameModes() {
        return gameModes;
    }

    public void setGameModes(List<String> gameModes) {
        this.gameModes = CollectionValidator.requireNonEmptyList(gameModes, "gameModes");
    }

    public LinkedHashSet<String> getTeams() {
        return teams;
    }

    public void setTeams(LinkedHashSet<String> teams) {
        this.teams = new LinkedHashSet<>(CollectionValidator.requireNonEmptySet(teams, "teams"));
    }

    public Vector<String> getPrizes() {
        return prizes;
    }

    public void setPrizes(Vector<String> prizes) {
        this.prizes = CollectionValidator.requireNonEmptyVector(prizes, "prizes");
    }

    public Map<String, String> getTeamScores() {
        return teamScores;
    }

    public void setTeamScores(Map<String, String> teamScores) {
        this.teamScores = CollectionValidator.requireNonEmptyMap(teamScores, "teamScores");
    }

    @Override
    public String toString() {
        return "GamingTournament [players=" + players + ", gameModes=" + gameModes
                + ", teams=" + teams + ", prizes=" + prizes + ", teamScores=" + teamScores + "]";
    }
}
