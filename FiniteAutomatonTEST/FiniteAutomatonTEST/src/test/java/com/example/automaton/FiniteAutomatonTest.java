package com.example.automaton;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FiniteAutomatonTest {
    private final FiniteAutomaton automaton = new FiniteAutomaton();

    @ParameterizedTest(name = "recognize(\"{0}\") -> {1}")
    @CsvSource(value = {
            "abcTESTabc,F",
            "TEST,F",
            "abcTES,3",
            "TES,3",
            "TE,2",
            "T,1",
            "abc,0",
            "'',0",
            "TTTEST,F",
            "TETEST,F",
            "abcTExTESTxyz,F",
            "test,0",
            "Test,0",
            "abcTEX,0",
            "abcTEabc,0",
            "abcTS,0",
            "TTES,3",
            "TTE,2",
            "TT,1"
    })
    void shouldReturnCorrectFinalState(String input, String expectedState) {
        assertEquals(expectedState, automaton.recognize(input));
    }

    @Test
    void shouldRejectNullInput() {
        assertThrows(IllegalArgumentException.class,
                () -> automaton.recognize(null));
    }
}
