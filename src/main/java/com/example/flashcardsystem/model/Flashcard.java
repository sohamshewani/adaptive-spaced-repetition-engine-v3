```java
package com.example.flashcardsystem.model;

public class Flashcard {
    private int repetitions;

    public int getRepetitions() {
        return repetitions;
    }

    public void decrementRepetitions() {
        if (repetitions > 0) {
            repetitions--;
        }
    }

    public void incrementRepetitions() {
        repetitions++;
    }
}
```