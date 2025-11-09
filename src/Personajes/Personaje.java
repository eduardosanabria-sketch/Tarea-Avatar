package Personajes;

public class Personaje {
    protected String nombre;
    protected String nacion;
    protected String estadoDeAnimo;

    public Personaje(String nombre, String nacion) {
        this.nombre = nombre;
        this.nacion = nacion;
        estadoDeAnimo = "Feliz";


    }
    public Personaje(String nombre, String nacion, String estadoDeAnimo) {
        this.nombre = nombre;
        this.nacion = nacion;
        this.estadoDeAnimo = estadoDeAnimo;

    }
    public Personaje() {
        nacion="Tierra";
        nombre="Desconocido";
        estadoDeAnimo="enojado";
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getNacion() {
        return nacion;
    }
    public void setNacion(String nacion) {
        this.nacion = nacion;
    }
    public void presentacion(){
        System.out.println("Hola soy "+nombre+" de la nacion "+nacion+" y estoy "+estadoDeAnimo);
    }

    public String getEstadoDeAnimo() {
        return estadoDeAnimo;
    }
    public void setEstadoDeAnimo(String estadoDeAnimo) {
        this.estadoDeAnimo = estadoDeAnimo;
    }

    public String toString(){
        return nombre+" : "+nacion;
    }
}
