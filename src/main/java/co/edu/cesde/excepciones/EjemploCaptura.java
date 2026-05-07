package co.edu.cesde.excepciones;

public class EjemploCaptura {
    public static void main(String[] args) {
        ValidacionService servicio = new ValidacionService();
        System.out.println("===== Captura generica de excepciones =====");
        capturarExceptionGeneric(servicio);
        System.out.println("===== Captura especifica de excepciones =====");
        capturarExceptionEspecifica(servicio);
        System.out.println("===== Sin captura de excepciones =====");
        capturaConExceptionPersonalizada(servicio);
        System.out.println("===== Fin del programa =====");
    }

    public static void capturarExceptionGeneric(ValidacionService servicio) {
        try {
            servicio.validarEdad(-5);
            servicio.validarNombre("");
        } catch (Exception e) {
            System.out.println("[Generico] Error capturado: " + e.getMessage());
        }
    }

    public static void capturarExceptionEspecifica(ValidacionService servicio) {
        try {
            servicio.validarEdad(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("[Especifico] Error de validación de edad: " + e.getMessage());
        }
        try {
            servicio.validarNombre("");
        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación de nombre: " + e.getMessage());
        }
    }

    static void capturaConExceptionPersonalizada(ValidacionService servicio) {
        try {
            servicio.validarEdadConExcepcionPersonalizada(-5);
        } catch (EdadInvalidaException e) {
            System.out.println("[Personalizada] Error de validación de edad: " + e.getMessage() + " (Código: " + e.getCodigoError() + ")");
        }

        try {
            servicio.validarEdadConExcepcionPersonalizada(200);
        } catch (EdadInvalidaException e) {
            System.out.println("Error de negocio capturado!");
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("Código de error: " + e.getCodigoError());

            if (e.getCodigoError() == 1001) {
                System.out.println("Acción recomendada: rechazar registro por edad negativa");
            } else if (e.getCodigoError() == 1002) {
                System.out.println("Acción recomendada: rechazar registro por edad irreal.");
            }
        }

        try {
            servicio.validarEdadConExcepcionPersonalizada(25);
        } catch (EdadInvalidaException e) {
            System.out.println("Esto no se ejecutará porque la edad es válida.");
        }
    }


    }

