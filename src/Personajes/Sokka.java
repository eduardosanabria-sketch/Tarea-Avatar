package Personajes;

import Interfaces.IEstratega;

public class Sokka extends Personaje implements IEstratega {
    private boolean tengoBoomeran;

    public Sokka() {
        super("Sokka","Agua");
        this.tengoBoomeran = true;
    }

    public void setTengoBoomeran(boolean tengoBoomeran) {
        this.tengoBoomeran = tengoBoomeran;
    }
    public boolean getTengoBoomeran() {
        return tengoBoomeran;
    }
    //public String toString() {
       // return "Yo soy "+nombre+" de la nacion "+nacion;
   // }

    @Override
    public void planearBatalla() {
        System.out.println("Estoy  formulando un plan");
    }
}
