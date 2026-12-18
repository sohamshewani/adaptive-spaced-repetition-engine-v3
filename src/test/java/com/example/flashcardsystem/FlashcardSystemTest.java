```java
package com.example.flashcardsystem;

import com.example.flashcardsystem.engine.LeitnerEngine;
import com.example.flashcardsystem.engine.ForgettingCurveCalculator;
import com.example.flashcardsystem.storage.InMemoryFlashcardStorage;
import com.example.flashcardsystem.storage.FlashcardStorage;
import com.example.flashcardsystem.export.MarkdownExporter;
import com.example.flashcardsystem.model.Flashcard;
import com.example.flashcardsystem.model.Stats;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlashcardSystemTest {
    @Test
    public void testFlashcardSystem() throws FlashcardException {
        FlashcardStorage storage = new InMemoryFlashcardStorage();
        LeitnerEngine leitnerEngine = new LeitnerEngine();
        ForgettingCurveCalculator forgettingCurveCalculator = new ForgettingCurveCalculator();
        MarkdownExporter markdownExporter = new MarkdownExporter();
        FlashcardSystem system = new FlashcardSystem(storage, leitnerEngine, forgettingCurveCalculator, markdownExporter);

        Flashcard flashcard1 = new Flashcard();
        Flashcard flashcard2 = new Flashcard();
        storage.saveAllFlashcards(Stream.of(flashcard1, flashcard2).collect(Collectors.toList()));

        Stats stats = system.processFlashcardsAndReturnStats();
        assertEquals(2, stats.getTotalFlashcards());
    }
}
```