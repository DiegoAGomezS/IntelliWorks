package org.example.Exceptions;

public class CampoInmutableModificadoException extends RuntimeException {

    public CampoInmutableModificadoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
