import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class Main {
    public static String ruta= "config.txt";
    public static int baseEventos;

    public static void main(String[] args){
        ArrayList<Integer> datos = cargar_datos(ruta); 

        int ni= datos.get(0);
        baseEventos = datos.get(1);
        int nc = datos.get(2);
        int ns = datos.get(3);
        int tam1 = datos.get(4);
        int tam2 = datos.get(5);
        
        int eventosPorSensor = baseEventos/ni;

        Buzon buzonEntradaEventos = new Buzon("Buzon de entrada de eventos", Integer.MAX_VALUE);
        Buzon buzonAlertas = new Buzon("Buzon de alertas", Integer.MAX_VALUE);
        Buzon buzonClasificacion = new Buzon("Buzon para clasificacion", tam1);
        
        List<Buzon> buzones = new ArrayList<Buzon>();
        for(int i = 0; i< ns; i++){
            Buzon buzon = new Buzon("Buzon para consolidacion, servidor " + (i+1),tam2);
            Despliegue despliegue = new Despliegue(buzon);

            buzones.add(buzon);
            System.out.println("Servidor de despliegue " + (i+1) + " desplegado");
            despliegue.start();
        }

        Clasificador.setBuzonesConsolidacion(buzones);

        for(int i = 0; i<nc; i++){
            Clasificador clasificador = new Clasificador(buzonClasificacion); 
            System.out.println("Clasificador " + (i+1) + " desplegado");
            clasificador.start();
        }

        Administrador administrador = new Administrador(buzonAlertas, buzonClasificacion);
        System.out.println("Administrador desplegado");
        administrador.start();

        BrokerAnalizador broker = new BrokerAnalizador(buzonClasificacion, buzonEntradaEventos, buzonAlertas);
        System.out.println("Broker desplegado");
        broker.start();

        SensorIoT.setTipos(ns);        

        for (int i = 1; i<ni; i++){
            SensorIoT sensor = new SensorIoT(eventosPorSensor,buzonEntradaEventos);
            System.out.println("Sensor " + (i) + " desplegado");
            sensor.start();
        }

        SensorIoT sensor = new SensorIoT(eventosPorSensor + baseEventos % ni,buzonEntradaEventos);
        System.out.println("Sensor " + (ni) + " desplegado");
        sensor.start();
    }

    public static ArrayList<Integer> cargar_datos(String ruta){
        ArrayList<Integer> parametros= new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.contains("=")) {
                    String[] partes = linea.split("=");
                    if (partes.length >= 2) {
                        int valor = Integer.parseInt(partes[1].trim());
                        parametros.add(valor);
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al leer el archivo de configuración: " + e.getMessage());
        }
        return parametros;
    }
}

