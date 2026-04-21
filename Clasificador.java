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
            if (consumido.getNombre().equals(Evento.FIN)){
                centinela = false;
                cantidadClasificadores--;
                if (cantidadClasificadores==0) {
                    for (int i = 0; i < monitoresConsolidacion.size();i++){
                        System.out.println(i);
                        Buzon buzonCorrespondiente = monitoresConsolidacion.get(i);
                        buzonCorrespondiente.produce(new Evento(Evento.FIN,-1), Buzon.ESPERA_PASIVA);
                    }
                }

                System.out.println("Clasificador cerrado, quedan: " + cantidadClasificadores);
                
            }
            else{


                
                int tipo = consumido.getTipo();
                System.out.println(tipo);
                Buzon buzonCorrespondiente = monitoresConsolidacion.get(tipo-1);
                buzonCorrespondiente.produce(consumido,Buzon.ESPERA_PASIVA);
                /*
                for (int i = 0;i<monitoresConsolidacion.size();i++ ){
                    Buzon monitor = monitoresConsolidacion.get(i);
                    monitor.produce(consumido, centinela);
                }
                */
            }
        }
    }
}

