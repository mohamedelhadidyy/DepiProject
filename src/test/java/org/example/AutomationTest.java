package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AutomationTest {

    @Test
    void printsAutomationGreeting() {
        assertEquals("Hello for automation testing\nhello", Automation.message());
    }
}
