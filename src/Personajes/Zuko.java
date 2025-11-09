package Personajes;

import Interfaces.IMaestroFuego;


public class Zuko extends MaestroUnElemento implements IMaestroFuego {
    public Zuko() {
        super("Suko","Fuego");
    }

    @Override
    public void controlarFuego() {
        atacar();
        System.out.println("Fuego control");
    }

    @Override
    public void atacar() {
        System.out.println("Yo soy Suko y te ataco");


    }
}
