import Interfaces.*;
import Personajes.*;

import java.util.ArrayList;

public class ReunionEquipoAvatar {
    public static void main(String[] args) {
        ArrayList<Personaje> equipoAvatar = new ArrayList<>();
        Aang aang = new Aang();
        equipoAvatar.add(aang);
        Iroh iroh = new Iroh();
        equipoAvatar.add(iroh);
        Katara katara = new Katara();
        equipoAvatar.add(katara);
        Sokka sokka = new Sokka();
        equipoAvatar.add(sokka);
        Toph toph = new Toph();
        equipoAvatar.add(toph);
        Zuko zuko = new Zuko();
        equipoAvatar.add(zuko);
        for (Personaje personaje : equipoAvatar) {
            personaje.presentacion();
            if (personaje instanceof IEstratega estratega) {

                estratega.planearBatalla();
            }

            if (personaje instanceof ISabio sabio) {
                sabio.darConsejoFilosofico();
            }

           if (personaje instanceof IMaestroFuego mFuego){
                mFuego.controlarFuego();
            }

           if (personaje instanceof IMaestroAgua mAgua){
                mAgua.controlarAgua();
            }

           if(personaje instanceof IMaestroTierra mTierra){
                mTierra.controlarTierra();
            }

           if(personaje instanceof IMaestroAire mAire){
                mAire.controlarAire();
            }
            System.out.println("---------------------------");
        }

    }
}
