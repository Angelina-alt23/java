package com.example.automaton;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FiniteAutomaton automaton = new FiniteAutomaton();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Введіть рядок: ");
            String input = scanner.nextLine();

            String result = automaton.recognize(input);
            System.out.println("Кінцевий стан автомата: " + result);

            if (FiniteAutomaton.FINAL_STATE.equals(result)) {
                System.out.println("Послідовність TEST знайдена.");
            } else {
                System.out.println("Послідовність TEST не знайдена.");
            }
        }
    }
}
