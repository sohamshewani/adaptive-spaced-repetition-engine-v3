```java
package com.example.flashcardsystem.export;

import com.example.flashcardsystem.model.Flashcard;

public class MarkdownExporter {
    public void export(List<Flashcard> flashcards) {
        // Implementation to export flashcards to Markdown format
        // For simplicity, this prints the flashcards
        flashcards.forEach(System.out::println);
    }
}
```