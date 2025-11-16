package es.etg.dam.software;

public class Pruebas extends Thread {

    private Thread disenoThread;

    public Pruebas(Thread disenoThread) {
        this.disenoThread = disenoThread;
    }

    @Override
    public void run() {
        try {
            
            disenoThread.join();

            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            
        }
    }
}