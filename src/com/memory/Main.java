package com.memory;

import com.memory.menu.MainMenu;
import com.memory.persistence.StateStorage;

public class Main {
    public static void main(String[] args) {
        System.out.println("Carregando estado...");
        StateStorage.loadState();
        new MainMenu().run();
        System.out.println("Salvando estado...");
        StateStorage.saveState();
        System.out.println("Encerrado.");
    }
}
