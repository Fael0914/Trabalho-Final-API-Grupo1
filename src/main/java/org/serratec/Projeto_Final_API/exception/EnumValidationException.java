package org.serratec.Projeto_Final_API.exception;

public class EnumValidationException extends Exception {

    private static final long serialVersionUID = 1L;

    public EnumValidationException(String message) {
        super(message);
    }
}