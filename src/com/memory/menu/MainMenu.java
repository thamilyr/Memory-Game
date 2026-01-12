package com.memory.menu;

import com.memory.modelo.CardCollection;
import com.memory.modelo.Game;
import com.memory.persistence.State;
import com.memory.persistence.StateStorage;

import java.util.*;

public class MainMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final StateStorage storage = new StateStorage();
    private State state;

    public MainMenu() {
        this.state = storage.load();
        if (state.getCollections() == null) {
            state.setCollections(new ArrayList<>());
        }
        if (state.getPausedGames() == null) {
            state.setPausedGames(new ArrayList<>());
        }
    }

    public void run() {
        while (true) {
            System.out.println("""
            =============================
                   MENU PRINCIPAL
            =============================
            1 - Criar coleção de cartas
            2 - Iniciar jogo
            3 - Continuar jogo pausado
            4 - Sair
            =============================
            """);

            System.out.print("Escolha: ");
            int op = Integer.parseInt(scanner.nextLine());

            switch (op) {
                case 1 -> createCollection();
                case 2 -> startGame();
                case 3 -> continueGame();
                case 4 -> {
                    System.out.println("Saindo...");
                    storage.save(state);
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }
        }
    }

    private void createCollection() {
        System.out.print("Nome da coleção: ");
        String name = scanner.nextLine();

        System.out.print("Quantidade de cartas (mínimo 10): ");
        int n = Integer.parseInt(scanner.nextLine());

        if (n < 10) {
            System.out.println("A coleção deve ter pelo menos 10 cartas!");
            return;
        }

        List<String> contents = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            System.out.print("Conteúdo da carta " + (i + 1) + ": ");
            contents.add(scanner.nextLine());
        }

        state.getCollections().add(new CardCollection(name, contents));
        storage.save(state);
        System.out.println("Coleção criada com sucesso!");
    }

    private void startGame() {
        if (state.getCollections().isEmpty()) {
            System.out.println("Nenhuma coleção criada!");
            return;
        }

        System.out.println("Escolha uma coleção:");
        for (int i = 0; i < state.getCollections().size(); i++) {
            System.out.println((i + 1) + " - " + state.getCollections().get(i).getNome());
        }

        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        CardCollection col = state.getCollections().get(idx);

        Game game = new Game(col);
        state.getPausedGames().add(game);
        storage.save(state);

        System.out.println("Jogo iniciado!");
    }

    private void continueGame() {
        if (state.getPausedGames().isEmpty()) {
            System.out.println("Nenhum jogo pausado!");
            return;
        }

        System.out.println("Jogos pausados:");
        for (int i = 0; i < state.getPausedGames().size(); i++) {
            System.out.println((i + 1) + " - Jogo " + (i + 1));
        }

        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        Game game = state.getPausedGames().get(idx);

        System.out.println("Retomando jogo...");
    }
}
