
public class Despliegue extends Thread{
    private Buzon monitorConsolidacion;

public Despliegue(Buzon MonitorConsolidacion){
    this.monitorConsolidacion = MonitorConsolidacion;
}

@Override
    public void run(){
        int tiempoProcesamiento = (int) (Math.random() * (1000 - 100 + 1) + 100);
        boolean centinela = true;
        while(centinela){
            try {
                
                Evento consumido = monitorConsolidacion.consumir(Buzon.ESPERA_PASIVA);
                if (consumido.getNombre().equals(Evento.FIN)){
                    Thread.sleep(tiempoProcesamiento);
                    System.out.println("Termino un despliegue");
                    centinela= false;
                } else {Thread.sleep(tiempoProcesamiento);}
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
            
        }
    }

}
