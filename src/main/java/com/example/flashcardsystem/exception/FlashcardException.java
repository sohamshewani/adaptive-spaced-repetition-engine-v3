```java
package com.example.flashcardsystem.exception;

public class FlashcardException extends RuntimeException {
    public FlashcardException(String message, Throwable cause) {
        super(message, cause);
    }
}
```