package Personajes;

import Interfaces.IMaestroFuego;
import Interfaces.ISabio;

public class Iroh extends MaestroUnElemento implements ISabio , IMaestroFuego {
    public Iroh() {
        super("Iroh","Fuego");
    }

    @Override
    public void darConsejoFilosofico() {
        System.out.println("El orgullo no es lo opuesto a la vergüenza, sino su fuente. La verdadera humildad es el único antídoto contra la vergüenza");
    }

    @Override
    public void atacar() {
        System.out.println("Yo soy Iroh y te ataco");
    }

    @Override
    public void controlarFuego() {
        atacar();
        System.out.println("Fuego Control");
    }
}
