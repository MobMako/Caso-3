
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
        while(contador <= Main.baseEventos){
            Evento consumido = monitorEntradaEventos.consumir(Buzon.ESPERA_PASIVA);
            int verificar = random.nextInt(201);
            System.out.println("[Broker Analizador] consumio: " + consumido.getNombre() + " desde: " + monitorEntradaEventos.getNombre()) ;
            if(verificar%8== 0){
                    boolean isWaiting = !monitorAlertas.produce(consumido, Buzon.ESPERA_SEMIACTIVA);
                    while (isWaiting){
                        Thread.yield();
                        isWaiting = !monitorAlertas.produce(consumido, Buzon.ESPERA_SEMIACTIVA);
                    }
                    System.out.println(consumido.getNombre() +" Evento mandado a Buzon de Alertas");
            }
            else{
                boolean isWaiting = !monitorClasificacion.produce(consumido, Buzon.ESPERA_SEMIACTIVA);
                    while (isWaiting){
                        Thread.yield();
                        isWaiting = !monitorClasificacion.produce(consumido, Buzon.ESPERA_SEMIACTIVA);
                    }
                System.out.println(consumido.getNombre() +" mandado a Buzon de Clasificacion");
            }
            contador++;
        }
        boolean isWaiting = !monitorAlertas.produce(Evento.FIN, Buzon.ESPERA_SEMIACTIVA);
            while (isWaiting){
                Thread.yield();
                isWaiting = !monitorAlertas.produce(Evento.FIN, Buzon.ESPERA_SEMIACTIVA);
            }
        System.out.println("[Broker Analizador] envio evento FIN a Buzon de Administrador");           
        System.out.println("[Broker Analizador] Apagado");
    }
}
