import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Palpito {

    // Constantes de clase (todos los tiempos están en milisegundos).
    public static final int RETRASO_MASTER=0;
    public static final int CADENCIA_MASTER=2000;

    public static final int RETRASO_JUGADOR1=250;
    public static final int CADENCIA_JUGADOR1=1000;

    public static final int RETRASO_JUGADOR2=250;
    public static final int CADENCIA_JUGADOR2=1000;

    public static final int RETRASO_IMPRESOR=500;
    public static final int CADENCIA_IMPRESOR=2000;

    // creamos 4 hilos porque cada una de nuestras clases irán por uno
    public static final int NUMERO_HILOS = 4;

    public static final int TOPE_MAXIMO = 1000;

    volatile Buzon l_Buzon = new Buzon();

    public static void main(final String... args) {

        Palpito l_Palpito = new Palpito();

        // Crea un pool de tantos hilos como tareas tengamos en paralelo.
        ScheduledExecutorService l_EjecutorPlan = Executors.newScheduledThreadPool(NUMERO_HILOS);

            // Crea un objeto Runnable diferente para cada tarea.
            Runnable l_Jugador1 = new Jugador1(l_Palpito.l_Buzon);
            Runnable l_Jugador2 = new Jugador2(l_Palpito.l_Buzon);
            Runnable l_Impresor = new Impresor(l_Palpito.l_Buzon);
            Runnable l_Master = new Master(l_Palpito.l_Buzon);

            // Programa el ejecutor, se inicia a los 2 segundos y después se va ejecutando cada 3 segundos.
            l_EjecutorPlan.scheduleWithFixedDelay(l_Master, RETRASO_MASTER, CADENCIA_MASTER, TimeUnit.MILLISECONDS);
            l_EjecutorPlan.scheduleWithFixedDelay(l_Jugador1, RETRASO_JUGADOR1, CADENCIA_JUGADOR1, TimeUnit.MILLISECONDS);
            l_EjecutorPlan.scheduleWithFixedDelay(l_Jugador2, RETRASO_JUGADOR2, CADENCIA_JUGADOR2, TimeUnit.MILLISECONDS);
            l_EjecutorPlan.scheduleWithFixedDelay(l_Impresor, RETRASO_IMPRESOR, CADENCIA_IMPRESOR, TimeUnit.MILLISECONDS);

    }   // main()


}   // Palpito



class Master implements Runnable {

    private boolean l_ganador;

    private Buzon a_Buzon = null;   //  Buzón para intercambio de información entre objetos.


    public Master(Buzon p_Buzon)
    {
        a_Buzon = p_Buzon;
    }


    @Override
    public void run()
    {

        Math.random();
        Random l_Aleatorio = new Random();

        int l_LanzarDados_J1 = l_Aleatorio.nextInt(20)+1;
        int l_LanzarDados_J2 = l_Aleatorio.nextInt(20)+1;

        Buzon l_Buzon = new Buzon();
        l_Buzon.setA_ResultadoDadosJ1(l_LanzarDados_J1);
        l_Buzon.setA_ResultadoDadosJ2(l_LanzarDados_J2);

        if (l_LanzarDados_J1 > l_LanzarDados_J2){
            l_Buzon.setA_Ganador("Jugador1");
        }else{
            if (l_LanzarDados_J1 < l_LanzarDados_J2){
                l_Buzon.setA_Ganador("Jugador2");
            }else {
                l_Buzon.setA_Ganador("Empate");
            }
        }

        }   //run()

}   // Master



class Jugador1 implements Runnable {

    private Buzon a_Buzon = null;

    public  Jugador1(Buzon p_Buzon)
    {
        a_Buzon = p_Buzon;
    }


    @Override
    public void run()
    {
        String l_Ganador = a_Buzon.getA_GanadorJ1();
        int resultado = a_Buzon.getA_ResultadoDadosJ1();
        if (resultado == 20){
            a_Buzon.setA_GanadorJ1("J1 Gana");
        }else{
            if (resultado >= 10){
                a_Buzon.setA_GanadorJ1("J1 Gana");
            } else {
                a_Buzon.setA_GanadorJ1("J1 Pierde");
            }
        }if (resultado < 10){
            a_Buzon.setA_GanadorJ1("J1 Pierde");
        }

    }   //run()

}   // Jugador1

class Jugador2 implements Runnable {

    private Buzon a_Buzon = null;

    public  Jugador2(Buzon p_Buzon)
    {
        a_Buzon = p_Buzon;
    }


    @Override
    public void run()
    {

        int resultado = a_Buzon.getA_ResultadoDadosJ2();
        if (resultado == 20){
            a_Buzon.setA_GanadorJ2("J2 Gana");
        }else{
            if (resultado >= 10){
                a_Buzon.setA_GanadorJ2("J2 Gana");
            } else {
                a_Buzon.setA_GanadorJ2("J2 Pierde");
            }
        }if (resultado < 10){
        a_Buzon.setA_GanadorJ2("J2 Pierde");
    }

    }   //run()

}   // Jugador2



class Impresor implements Runnable {

    private Buzon a_Buzon = null;


    public Impresor (Buzon p_Buzon)
    {
        a_Buzon = p_Buzon;
    }


    @Override
    public void run()
    {
        String l_Ganador = a_Buzon.getA_Ganador();
        for (int l_Contador = 0; l_Contador < Palpito.TOPE_MAXIMO; l_Contador++) {
            if (l_Ganador.equals("J1 Gana")) {
                System.out.println("Mano " + l_Contador + "\n" + l_Ganador + "Jugador 1" + a_Buzon.getA_ResultadoDadosJ1() + ", " +  a_Buzon.getA_GanadorJ1() +
                        "\n" + l_Ganador + "Jugador 2" + a_Buzon.getA_ResultadoDadosJ2() + ", " +  a_Buzon.getA_GanadorJ2());
            } else {
                if (!l_Ganador.equals("J1 Pierde")) {
                    System.out.println();
                }
            }
        }


    }   // run()

}   // Impresor



class Buzon {

    // Variables que guardaremos en nuestro Buzon
    private int a_ResultadoDadosJ1 = 0;
    private int a_ResultadoDadosJ2 = 0;
    private String a_Ganador;
    private String a_GanadorJ1;
    private String a_GanadorJ2;

    // Getters y Setters
    public int getA_ResultadoDadosJ1() {
        return a_ResultadoDadosJ1;
    }

    public void setA_ResultadoDadosJ1(int a_ResultadoDadosJ1) {
        this.a_ResultadoDadosJ1 = a_ResultadoDadosJ1;
    }

    public int getA_ResultadoDadosJ2() {
        return a_ResultadoDadosJ2;
    }

    public void setA_ResultadoDadosJ2(int a_ResultadoDadosJ2) {
        this.a_ResultadoDadosJ2 = a_ResultadoDadosJ2;
    }

    public String getA_Ganador() {
        return a_Ganador;
    }

    public void setA_Ganador(String a_Ganador) {
        this.a_Ganador = a_Ganador;
    }

    public String getA_GanadorJ1() {
        return a_GanadorJ1;
    }

    public void setA_GanadorJ1(String a_GanadorJ1) {
        this.a_GanadorJ1 = a_GanadorJ1;
    }

    public String getA_GanadorJ2() {
        return a_GanadorJ2;
    }

    public void setA_GanadorJ2(String a_GanadorJ2) {
        this.a_GanadorJ2 = a_GanadorJ2;
    }
}   // Buzon
