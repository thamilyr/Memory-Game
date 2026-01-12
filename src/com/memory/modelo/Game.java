package com.memory.modelo;

import java.util.*;
import java.util.stream.Collectors;

public class Game {

    public String id;
    public String collectionName;
    public List<Card> board;

    public int moves = 0;
    public int hits = 0;

    public boolean finished = false;

    public Game() {}

    // Criar novo jogo a partir de coleção
    public Game(CardCollection collection) {
        this.id = UUID.randomUUID().toString().substring(0, 8);
        this.collectionName = collection.getName();

        // Cria cartas duplicadas caso queira trabalhar com pares
        this.board = collection.getContents().stream()
                .map(Card::new)
                .collect(Collectors.toList());

        Collections.shuffle(board);
    }

    // Verifica se todas as cartas foram removidas
    public boolean isComplete() {
        return board.stream().allMatch(c -> c.removed);
    }
}
