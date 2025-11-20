package com.agenciaviagem.exception;

/**
 * Exceção lançada quando há conflito de dados (duplicados, violação de constraints)
 */
public class ConflictException extends RuntimeException {
    
    public ConflictException(String message) {
        super(message);
    }
}
