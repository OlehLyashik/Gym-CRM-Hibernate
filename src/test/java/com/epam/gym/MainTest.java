package com.epam.gym;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@EnabledIfSystemProperty(named = "run.db.tests", matches = "true")
class MainTest {

    @Test
    void shouldRunMainApplicationFlowWithoutErrors() {
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }
}