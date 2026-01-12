package com.memory.menu;

import com.memory.modelo.Card;
import com.memory.modelo.Game;
import com.memory.persistence.StateStorage;
import com.memory.servico.GameService;
import com.memory.servico.ShuffleService;

import java.util.Scanner;

public class GameMenu {

    private final Scanner scanner = new Scanner(System.in);
    private final Game game;

    public GameMenu(Game game) {
        this.game = game;
        ShuffleService.shuffleMaintainRemoved(game.board);
    }

    public void run() {
        while (true) {
            System.out.println("\n=== JOGO " + game.id + " ===");
            GameService.displayBoard(game.board);

            System.out.println("""
            ------------------------------
            1 - Virar 2 cartas
            2 - Pausar jogo
            ------------------------------
            """);

            System.out.print("Escolha: ");
            int op = Integer.parseInt(scanner.nextLine());

            switch (op) {
                case 1 -> flipCards();
                case 2 -> {
                    System.out.println("Jogo pausado!");
                    StateStorage.saveState();
                    return;
                }
                default -> System.out.println("Opção inválida!");
            }

            if (game.isComplete()) {
                finishGame();
                return;
            }
        }
    }

    private void flipCards() {
        System.out.print("Posição da carta 1: ");
        int p1 = Integer.parseInt(scanner.nextLine());

        System.out.print("Posição da carta 2: ");
        int p2 = Integer.parseInt(scanner.nextLine());

        GameService.flip(game, p1, p2);
        StateStorage.saveState();
    }

    private void finishGame() {
        game.finished = true;
        double rate = (game.hits * 100.0) / game.moves;

        System.out.println("\n🏁 JOGO CONCLUÍDO!");
        System.out.println("Total de lances: " + game.moves);
        System.out.println("Acertos: " + game.hits);
        System.out.printf("Percentual: %.2f%%\n", rate);

        StateStorage.state.pausedGames.removeIf(g -> g.id.equals(game.id));
        StateStorage.saveState();
    }
}
