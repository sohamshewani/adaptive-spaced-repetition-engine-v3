package com.example.flashcardsystem;

import com.example.flashcardsystem.model.Flashcard;
import com.example.flashcardsystem.storage.FlashcardStorage;
import com.example.flashcardsystem.engine.LeitnerEngine;
import com.example.flashcardsystem.engine.ForgettingCurveCalculator;
import com.example.flashcardsystem.exception.FlashcardException;

import java.util.List;
import java.util.Map;

public class FlashcardSystem {
    private final FlashcardStorage storage;
    private final LeitnerEngine leitnerEngine;
    private final ForgettingCurveCalculator forgettingCurveCalculator;

    public FlashcardSystem() {
        this.storage = new FlashcardStorage();
        this.leitnerEngine = new LeitnerEngine();
        this.forgettingCurveCalculator = new ForgettingCurveCalculator();
    }

    public void add_flashcard(String question, String answer) throws FlashcardException {
        Flashcard flashcard = new Flashcard(question, answer);
        storage.addFlashcard(flashcard);
    }

    public void remove_flashcard(String question) throws FlashcardException {
        storage.removeFlashcard(question);
    }

    public List<Flashcard> get_all_flashcards() {
        return storage.getAllFlashcards();
    }

    public Map<String, Stats> get_stats() {
        return forgettingCurveCalculator.calculateStats(storage.getAllFlashcards());
    }

    public void export_to_markdown() {
        new MarkdownExporter().export(storage.getAllFlashcards());
    }
}