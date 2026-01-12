package com.memory.persistence;

import com.memory.modelo.CardCollection;
import com.memory.modelo.Game;

import java.util.ArrayList;
import java.util.List;

public class State {

    private List<CardCollection> collections;
    private List<Game> pausedGames;

    public State() {
        this.collections = new ArrayList<>();
        this.pausedGames = new ArrayList<>();
    }

    public List<CardCollection> getCollections() {
        return collections;
    }

    public void setCollections(List<CardCollection> collections) {
        this.collections = collections;
    }

    public List<Game> getPausedGames() {
        return pausedGames;
    }

    public void setPausedGames(List<Game> pausedGames) {
        this.pausedGames = pausedGames;
    }
}

