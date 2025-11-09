import Personajes.Aang;
import Personajes.Katara;
import Personajes.Sokka;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Sokka sokka = new Sokka();
        sokka.presentacion();
        System.out.println(sokka);
        Katara katara = new Katara();
        katara.controlarAgua();
        katara.presentacion();
        System.out.println(katara);
        Aang aang = new Aang();
        aang.presentacion();
        aang.controlarAgua();
        aang.controlarAire();
        aang.controlarFuego();
        aang.controlarTierra();
        System.out.println(aang);
        aang.setEstaEnEstadoAvatar(true);
        aang.controlarAgua();
        aang.controlarAire();
        aang.controlarFuego();
        aang.controlarTierra();

    }

}