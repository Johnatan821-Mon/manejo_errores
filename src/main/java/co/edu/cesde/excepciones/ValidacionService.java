package co.edu.cesde.excepciones;

public class ValidacionService {
    public void validarEdad(int edad) {
        if (edad<0 || edad>120) {
            throw new IllegalArgumentException("Edad no válida: " + edad + ". Debe estar entre 0 y 120.");

        }
        System.out.println("Edad válida: " + edad);

    }
    public void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío.");
        }
        System.out.println("Nombre válido: " + nombre);
    }

    public void validarEdadConExcepcionPersonalizada(int edad) {
        if (edad < 0) {
            throw new EdadInvalidaException("Edad no puede ser negativa: " + edad, 1001);
        } else if (edad > 120) {
            throw new EdadInvalidaException("Edad no puede ser mayor a 120: " + edad, 1002);
        }
        System.out.println("Edad válida: " + edad);
    }



}
