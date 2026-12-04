package com.example.automaton;

/**
 * Детермінований скінченний автомат, який шукає підрядок "TEST".
 *
 * Стани:
 * 0 — збігів немає;
 * 1 — знайдено "T";
 * 2 — знайдено "TE";
 * 3 — знайдено "TES";
 * F — знайдено повне слово "TEST".
 */
public class FiniteAutomaton {
    public static final String FINAL_STATE = "F";

    /**
     * Повертає кінцевий стан автомата після читання всього рядка.
     * Пошук чутливий до регістру.
     */
    public String recognize(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Вхідний рядок не може бути null");
        }

        int state = 0;

        for (int i = 0; i < input.length(); i++) {
            char symbol = input.charAt(i);

            switch (state) {
                case 0 -> state = (symbol == 'T') ? 1 : 0;
                case 1 -> {
                    if (symbol == 'E') state = 2;
                    else if (symbol == 'T') state = 1;
                    else state = 0;
                }
                case 2 -> {
                    if (symbol == 'S') state = 3;
                    else if (symbol == 'T') state = 1;
                    else state = 0;
                }
                case 3 -> {
                    if (symbol == 'T') return FINAL_STATE;
                    else state = 0;
                }
                default -> throw new IllegalStateException("Невідомий стан автомата: " + state);
            }
        }

        return String.valueOf(state);
    }
}
