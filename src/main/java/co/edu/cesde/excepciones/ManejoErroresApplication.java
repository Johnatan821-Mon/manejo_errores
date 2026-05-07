package co.edu.cesde.excepciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ManejoErroresApplication {
    public static void main(String[] args) {
        SpringApplication.run(ManejoErroresApplication.class, args);

        ValidacionService servicio = new ValidacionService();
        System.out.println("===== Captura generica de excepciones =====");
        EjemploCaptura.capturarExceptionGeneric(servicio);
        System.out.println("===== Captura especifica de excepciones =====");
        EjemploCaptura.capturarExceptionEspecifica(servicio);
        System.out.println("===== Sin captura de excepciones =====");
        EjemploCaptura.capturaConExceptionPersonalizada(servicio);
        System.out.println("===== Fin del programa =====");




    }}