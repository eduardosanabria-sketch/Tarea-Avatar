package Personajes;


import Interfaces.IMaestroTierra;

public class Toph extends MaestroUnElemento implements IMaestroTierra {

   public Toph() {
       super("Toph","Tierra");

   }



    @Override
    public void controlarTierra() {
       atacar();
       System.out.println("Tierra control");
    }

    @Override
    public void atacar() {
        System.out.println("Yo soy Toph y te ataco");

    }
}
