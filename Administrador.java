import java.util.Random;

public class Administrador extends Thread{
    
    private Buzon buzonAlertas;
    private Buzon buzonClasificacion;
    private boolean termino = false;
    private Random random = new Random();
                

    Administrador(Buzon buzonAlertas, Buzon buzonClasificacion){
        this.buzonAlertas = buzonAlertas;
        this.buzonClasificacion = buzonClasificacion;
    }

    @Override
    public void run(){

        while(!termino) {
            
            System.out.println("Administrador intenta consumir del buzon de alertas");

            Evento evento = buzonAlertas.consumir(Buzon.ESPERA_SEMIACTIVA);
            while (evento == Evento.FALSO){
                Thread.yield();
                evento = buzonAlertas.consumir(Buzon.ESPERA_SEMIACTIVA);
            } 
            
            if (evento == Evento.FIN){
                termino = true; 
                for(int i = 0; i<SensorIoT.getTipos(); i++){
                    boolean isWaiting = !buzonClasificacion.produce(Evento.FIN, Buzon.ESPERA_SEMIACTIVA);
                    while (isWaiting){
                        Thread.yield();
                        isWaiting = !buzonClasificacion.produce(Evento.FIN, Buzon.ESPERA_SEMIACTIVA);
                    }
                    System.out.println("\nAdministrador envio evento de fin al buzon de clasificadores\n");
                }
                System.out.println("\nAdministrador TERMINO\n");

            } else {

                boolean isInofensivo = (random.nextInt(21)%4) == 0 ;
                
                if (isInofensivo){
                    boolean isWaiting = !buzonClasificacion.produce(evento, Buzon.ESPERA_SEMIACTIVA);
                    while (isWaiting){
                        Thread.yield();
                        isWaiting = !buzonClasificacion.produce(evento, Buzon.ESPERA_SEMIACTIVA);
                    }
                    System.out.println("\nEl administrador envio el " + evento.getNombre()+" al buzon de clasificadores"+"\n");
                } else {
                    System.out.println("\nEl administrador descarto el " + evento.getNombre()+"\n");
                }

            }   
        }
    }
}
