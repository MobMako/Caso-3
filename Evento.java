
public class Evento {
    private String nombre;
    private int tipo;
    public static final Evento FALSO = new Evento("false",-2);
    public static final Evento FIN = new Evento("fin",-1);
    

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
