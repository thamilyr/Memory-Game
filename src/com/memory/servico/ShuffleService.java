package com.memory.servico;

import com.memory.modelo.Card;

import java.util.Collections;
import java.util.List;

public class ShuffleService {

    public void shuffle(List<Card> cards) {
        Collections.shuffle(cards);
    }
}
