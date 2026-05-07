package co.edu.cesde.excepciones;

public class EdadInvalidaException  extends RuntimeException {
    private final int codigoError;

    public EdadInvalidaException(String mensaje, int codigoError) {
        super(mensaje);
        this.codigoError = codigoError;
    }

    public int getCodigoError() {
        return codigoError;
    }


}
