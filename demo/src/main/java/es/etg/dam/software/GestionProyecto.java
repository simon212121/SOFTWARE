package es.etg.dam.software;

public class GestionProyecto {

    public static void main(String[] args) {

        System.out.println("Iniciando tareas...");

        Analisis analisis = new Analisis();
        Diseno diseno = new Diseno();
        Codificacion codificacion = new Codificacion(analisis, diseno);
        Pruebas pruebas = new Pruebas(diseno);

        analisis.start();
        diseno.start();
        codificacion.start();
        pruebas.start();

        try {
            analisis.join();
            diseno.join();
            codificacion.join();
            pruebas.join();
        } catch (InterruptedException e) {    
        }

            System.out.println("Todas las tareas han finalizado.");
    }
}