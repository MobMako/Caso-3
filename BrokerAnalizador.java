
import java.util.Random;
public class BrokerAnalizador extends Thread{
    private final Buzon monitorEntradaEventos;
    private final Buzon monitorClasificacion;
    private final Buzon monitorAlertas;


    public BrokerAnalizador(Buzon monitorClasificacion, Buzon monitorEntradaEventos, Buzon monitorAlertas){
        this.monitorEntradaEventos=monitorEntradaEventos;
        this.monitorAlertas=monitorAlertas;
        this.monitorClasificacion=monitorClasificacion;
    }

    @Override
    public void run(){
        Random random = new Random();
        int contador= 1;
        while(contador <= Main.numEventos){
            Evento consumido = monitorEntradaEventos.consumir(Buzon.ESPERA_PASIVA);
            int verificar = random.nextInt(201);
            System.out.println("Se ha consumido el evento con id: " + consumido.getNombre() + " desde: " + monitorEntradaEventos.getNombre()) ;
            if(verificar%8== 0){
                    monitorAlertas.produce(consumido, Buzon.ESPERA_SEMIACTIVA);
                    System.out.println(consumido.getNombre() +" Evento mandado a Buzon de Alertas");
            }
            else{
                monitorClasificacion.produce(consumido, Buzon.ESPERA_SEMIACTIVA);
                System.out.println(consumido.getNombre() +" mandado a Buzon de Clasificacion");
            }
            contador++;
        }
        
        while (monitorAlertas.produce(evento, Buzon.ESPERA_SEMIACTIVA)){Thread.yield();}
        System.out.println("Termino el Broker");
    }
}
