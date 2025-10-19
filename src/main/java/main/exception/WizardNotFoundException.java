package main.exception;

public class WizardNotFoundException extends RuntimeException {
    public WizardNotFoundException(String message) {
        super(message);
    }
}
