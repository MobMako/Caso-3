import java.util.ArrayList;
import java.util.List;

public class Clasificador extends Thread{
    private Buzon monitorClasificacion;
    private static List<Buzon> monitoresConsolidacion = new ArrayList<Buzon>();
    private static int cantidadClasificadores = 0;

    public Clasificador(Buzon MonitorClasificacion){
        this.monitorClasificacion = MonitorClasificacion;
        cantidadClasificadores++;
    }

    public static void setBuzonesConsolidacion(List<Buzon> MonitoresConsolidacion){
        monitoresConsolidacion = MonitoresConsolidacion;
    }

    @Override
    public void run(){
        boolean centinela = true;
        while(centinela){
            Evento consumido = monitorClasificacion.consumir(Buzon.ESPERA_PASIVA);
            if (consumido == Evento.FIN){
                centinela = false;
                cantidadClasificadores--;
                if (cantidadClasificadores==0) {
                    for (int i = 0; i < monitoresConsolidacion.size();i++){
                        Buzon buzonCorrespondiente = monitoresConsolidacion.get(i);
                        buzonCorrespondiente.produce(Evento.FIN, Buzon.ESPERA_PASIVA);
                        System.out.println("Un clasificador envio Evento de FIN a Buzon: "+i);
                    }
                }

                System.out.println("Clasificador cerrado, quedan: " + cantidadClasificadores);
                
            }
            else{


                
                int tipo = consumido.getTipo();
                Buzon buzonCorrespondiente = monitoresConsolidacion.get(tipo-1);
                buzonCorrespondiente.produce(consumido,Buzon.ESPERA_PASIVA);
                System.out.println("Un clasificador envio evento de tipo: "+tipo+" Al buzon de despliegue tipo: "+tipo);
            }
        }
    }
}

