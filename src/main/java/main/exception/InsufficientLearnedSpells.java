package main.exception;

public class InsufficientLearnedSpells extends RuntimeException {
    public InsufficientLearnedSpells(String message) {
        super(message);
    }
}
