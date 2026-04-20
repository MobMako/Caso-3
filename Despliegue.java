
public class Despliegue extends Thread{
    private Buzon monitorConsolidacion;

public Despliegue(Buzon MonitorConsolidacion){
    this.monitorConsolidacion = MonitorConsolidacion;
}

@Override
    public void run(){
        boolean centinela = true;
        while(centinela){
            try {
                int tiempoProcesamiento = (int) (Math.random() * (1000 - 100 + 1) + 100);
                Evento consumido = monitorConsolidacion.consumir(Buzon.ESPERA_PASIVA);
                if (consumido.getNombre().equals(Evento.FIN)){
                    Thread.sleep(tiempoProcesamiento);
                    System.out.println("Termino un despliegue");
                    centinela= false;
                }
            }
            catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
    }

}
