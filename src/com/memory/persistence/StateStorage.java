package com.memory.persistence;

import java.io.*;
import java.util.ArrayList;

public class StateStorage {

    private final File file = new File("data/state.dat");

    public void save(State state) {
        try {
            file.getParentFile().mkdirs(); // cria data/
            ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file));
            out.writeObject(state);
            out.close();
        } catch (Exception e) {
            System.out.println("Erro ao salvar estado: " + e.getMessage());
        }
    }

    public State load() {
        try {
            if (!file.exists()) {
                return new State(); // novo se não existir
            }
            ObjectInputStream in = new ObjectInputStream(new FileInputStream(file));
            State state = (State) in.readObject();
            in.close();

            if (state.getCollections() == null) {
                state.setCollections(new ArrayList<>());
            }
            if (state.getPausedGames() == null) {
                state.setPausedGames(new ArrayList<>());
            }

            return state;

        } catch (Exception e) {
            System.out.println("Erro ao carregar estado: " + e.getMessage());
            return new State();
        }
    }
}
