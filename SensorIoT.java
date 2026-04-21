import java.util.Random;

public class SensorIoT extends Thread{

    private static int idGenerator = 1;
    private static int tipos = 0;
    
    private int id;
    private int numEventos; 
    private Buzon buzonEventos;
    private Random random = new Random();


    SensorIoT(int numEventos, Buzon buzonEventos){
        this.id = idGenerator;
        idGenerator++;
        this.numEventos = numEventos;
        this.buzonEventos = buzonEventos;
    }

    public static void setTipos(int tipos){
        SensorIoT.tipos = tipos;
    }

    public static int getTipos(){
        return SensorIoT.tipos;
    }

    @Override
    public void run(){
        
        for(int i = 1; i <= numEventos; i++){
            Evento evento = generarEvento(i);
            System.out.println("[Sensor"+id+"] intentando enviar " +evento.getNombre());
            boolean isWaiting = !buzonEventos.produce(evento, Buzon.ESPERA_SEMIACTIVA);
            while (isWaiting){
                Thread.yield();
                isWaiting = !buzonEventos.produce(evento, Buzon.ESPERA_SEMIACTIVA);
            }
        }
        System.out.println("[Sensor"+id+"] Apagado");

    }

    public Evento generarEvento(int numEvento){
        String nombre = "Evento-"+id +"."+numEvento;
        Evento evento = new Evento(nombre,random.nextInt(tipos)+1);
        return evento;
    }

}