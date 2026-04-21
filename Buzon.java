import java.util.LinkedList;
import java.util.Queue;

public class Buzon{

    public static final boolean ESPERA_SEMIACTIVA = false;
    public static final boolean ESPERA_PASIVA = true;
    

    private String nombre;
    private double tamano; //counter en el ejemplo
    private Queue<Evento> colaEventos = new LinkedList<>(); //Lo que se consume o se produce

    public Buzon(String nombre, int tamano){
        this.nombre = nombre;
        this.tamano = tamano;
    }

    public synchronized int getCantidadEventos(){
        return colaEventos.size();
    }

    public String getNombre(){
        return this.nombre;
    }

    public synchronized Evento consumir(Boolean tipoEspera){
        while (colaEventos.isEmpty()){
            
            if (tipoEspera == ESPERA_PASIVA) {
                try{
                    System.out.println("["+nombre +"] vacio, consumidor esperando...");
                    wait(); // Espera pasiva 
                }
                catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            } else {
                //System.out.println("["+nombre +"] vacio, consumidor esperando... (Semiactivo) ");
                 //Espera semiactiva
                return Evento.FALSO;
            }
        }

        Evento eventoConsumido = colaEventos.remove();

        System.out.println("["+nombre + "] Se consumio: "+ eventoConsumido.getNombre() );
        System.out.println("["+nombre + "] liberado");
        notifyAll(); 
        return eventoConsumido;
    }

    public synchronized boolean produce(Evento evento, boolean tipoEspera) {
        while (this.getCantidadEventos() == tamano) {

            if (tipoEspera == ESPERA_PASIVA) {
                try{
                    System.out.println("["+nombre + "] lleno, productor esperando...");
                    wait(); // Espera pasiva
                }
                catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                }
            } else {
                //System.out.println("["+nombre +"] lleno, productor esperando... (Semiactivo)"); 
                return false; //Espera semiactiva
            }
        }
        colaEventos.add(evento);
        System.out.println("["+nombre + "] Se agrego: " + evento.getNombre());
        System.out.println("["+nombre + "] liberado");
        notifyAll(); // Wake up waiting consumers 
        return true;
    }
    
}
