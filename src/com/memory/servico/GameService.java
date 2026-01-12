package com.memory.servico;

import com.memory.modelo.Card;
import com.memory.modelo.CardCollection;
import com.memory.modelo.Game;

public class GameService {

    public void revealCard(Game game, int index) {
        if (index < 0 || index >= game.getCards().size()) {
            System.out.println("Índice inválido.");
            return;
        }

        Card card = game.getCards().get(index);
        if (card.isMatched()) {
            System.out.println("Carta já combinada!");
            return;
        }

        if (game.getRevealedCard() == null) {
            game.setRevealedCard(card);
        } else {
            Card first = game.getRevealedCard();
            if (first.getValue().equals(card.getValue())) {
                System.out.println("Par encontrado!");
                first.setMatched(true);
                card.setMatched(true);
                game.setScore(game.getScore() + 10);
            } else {
                System.out.println("Não combina!");
                game.setScore(Math.max(0, game.getScore() - 2));
            }
            game.setRevealedCard(null);
        }
    }

    public boolean checkVictory(Game game) {
        return game.getCards().stream().allMatch(Card::isMatched);
    }

    public Game createNewGame(CardCollection baseCollection) {
        return new Game(baseCollection.cloneAndShuffle());
    }
}
