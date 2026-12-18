all:
	javac -d bin src/main/java/com/example/**/*.java
	@echo Compiled Java files
	@echo To run tests: make test

test:
	java -cp bin com.example.flashcardsystemFLASHcardSystemTest
	@echo Tests completed