package com.memory.modelo;

public class Card {

    public String content;
    public boolean removed = false; // quando true significa espaço vazio

    public Card() {}

    public Card(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return removed ? "   " : "[" + content + "]";
    }

    public boolean isMatched() {
    }
}
