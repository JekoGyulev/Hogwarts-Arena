package main.exception;

public class LearningSameSpellTwice extends RuntimeException {
    public LearningSameSpellTwice(String message) {
        super(message);
    }
}
