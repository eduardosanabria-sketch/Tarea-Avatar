package Personajes;

import Interfaces.IMaestroLava;

public class Bolin extends MaestroUnElemento implements IMaestroLava{

    public Bolin() {
        super("Bolin","Tierra");
    }
    @Override
    public void controlarLava() {
        atacar();
        System.out.println("Lava Control");
    }

    @Override
    public void controlarTierra() {
        atacar();
        System.out.println("Tierra Control");
    }

    @Override
    public void atacar() {
        System.out.println("Soy Bolin y te ataco");
    }
}
