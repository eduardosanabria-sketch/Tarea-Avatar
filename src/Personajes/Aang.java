package Personajes;

import Interfaces.IMaestroAgua;
import Interfaces.IMaestroAire;
import Interfaces.IMaestroFuego;
import Interfaces.IMaestroTierra;

public class Aang extends Personaje implements IMaestroAgua, IMaestroAire, IMaestroFuego, IMaestroTierra {
    private boolean estaEnEstadoAvatar;
    public Aang() {
        super("Aang","Aire","Feliz");
        estaEnEstadoAvatar = false;
    }


    @Override
    public void controlarAgua() {
        if(estaEnEstadoAvatar) {
            System.out.println("Agua control, con todo el poder de mis vidas pasadas");
        }else {
            System.out.println("Agua control");
        }
    }

    @Override
    public void controlarAire() {
        if(estaEnEstadoAvatar) {
            System.out.println("Aire control, con todo el poder de mis vidas pasadas");
        }else {
            System.out.println("Aire control");
        }
    }

    @Override
    public void controlarFuego() {
        if(estaEnEstadoAvatar) {
            System.out.println("Fuego control, con todo el poder de mis vidas pasadas");
        }else {
            System.out.println("Fuego control");
        }
    }

    @Override
    public void controlarTierra() {
        if(estaEnEstadoAvatar) {
            System.out.println("Tierra control, con todo el poder de mis vidas pasadas");
        }else {
            System.out.println("Tierra control");
        }
    }
    public void setEstaEnEstadoAvatar(boolean estaEnEstadoAvatar) {
        this.estaEnEstadoAvatar = estaEnEstadoAvatar;
    }
    public boolean getEstaEnEstadoAvatar() {
        return estaEnEstadoAvatar;
    }
}
