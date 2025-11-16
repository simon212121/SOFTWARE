package es.etg.dam.software;

public class Codificacion extends Thread {

    private Thread analisisThread;
    private Thread disenoThread;

    public Codificacion(Thread analisisThread, Thread disenoThread) {
        this.analisisThread = analisisThread;
        this.disenoThread = disenoThread;
    }

    @Override
    public void run() {
        try {
            
            analisisThread.join();
            disenoThread.join();

            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            
        }
    }
}