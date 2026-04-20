
public class Evento {
    private String nombre;
    private int tipo;
    public static String FIN = "fin";
    

    Evento(String nombre, int tipo){
        this.nombre = nombre;
        this.tipo = tipo;
    }


    public String getNombre(){
        return this.nombre;
    }

    public int getTipo(){
        return this.tipo;
    }

    
}
