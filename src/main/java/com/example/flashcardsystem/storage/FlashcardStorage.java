```java
package com.example.flashcardsystem.storage;

import com.example.flashcardsystem.model.Flashcard;

public interface FlashcardStorage {
    List<Flashcard> fetchAllFlashcards() throws FlashcardException;
}
```