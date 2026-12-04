package com.example.anagram;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class JavaVersionDocTest {

    @Test
    void readmeStatesJava25Minimum() throws Exception {
        String readme = Files.readString(Path.of("README.md"));
        assertTrue(readme.contains("Java 25"),
                "README.md must state the Java 25 minimum");

        String claude = Files.readString(Path.of("CLAUDE.md"));
        assertTrue(claude.contains("Java 25"),
                "CLAUDE.md must state the Java 25 minimum");
    }
}
