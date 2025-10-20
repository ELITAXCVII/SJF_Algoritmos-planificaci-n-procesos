//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class ColaElementos {
    public static void main(String[] args) {
        Trabajo a = new Trabajo(3, 2);
        Trabajo b = new Trabajo(1, 4);
        Trabajo c = new Trabajo(3, 0);
        Trabajo d = new Trabajo(4, 1);
        Trabajo e = new Trabajo(2, 3);

        List<Trabajo> lista = Arrays.asList(c, e, b, a, d);


        System.out.println("Orden SJF según diagrama: " + lista);

        float inicioC = 0;
        float inicioE = inicioC + c.getRafaga();
        float inicioB = inicioE + e.getRafaga();
        float inicioA = inicioB + b.getRafaga();
        float inicioD = inicioA + a.getRafaga();

        float finC = inicioC + c.getRafaga();
        float finE = inicioE + e.getRafaga();
        float finB = inicioB + b.getRafaga();
        float finA = inicioA + a.getRafaga();
        float finD = inicioD + d.getRafaga();

        float esperaA = inicioA - a.getTiempoLlegada();
        float esperaB = inicioB - b.getTiempoLlegada();
        float esperaC = inicioC - c.getTiempoLlegada();
        float esperaD = inicioD - d.getTiempoLlegada();
        float esperaE = inicioE - e.getTiempoLlegada();


        float tiempoMedioEspera = (esperaA + esperaB + esperaC + esperaD + esperaE) / 5;
        float tiempoMedioRetorno = (finA + finB + finC + finD + finE) / 5;

        System.out.println("\n--TIEMPOS DE ESPERA--");
        System.out.println("A = " + esperaA);
        System.out.println("B = " + esperaB);
        System.out.println("C = " + esperaC);
        System.out.println("D = " + esperaD);
        System.out.println("E = " + esperaE);

        System.out.println("\n--TIEMPOS DE RETORNO--");
        System.out.println("A = " + finA);
        System.out.println("B = " + finB);
        System.out.println("C = " + finC);
        System.out.println("D = " + finD);
        System.out.println("E = " + finE);

        System.out.println("\nTEM = " + tiempoMedioEspera + " ut");
        System.out.println("TRM = " + tiempoMedioRetorno + " ut");
    }
}