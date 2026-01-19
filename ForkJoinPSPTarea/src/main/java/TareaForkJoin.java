import com.sun.tools.javac.Main;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

/***
 * El objetivo de esta segunda parte del trabajo es practicar la programación paralela con el framework
 * Fork-Join de Java, pero, esta vez, aplicando recursividad hasta determinado umbral.
 *
 * Tomando como base el programa desarrollado en el trabajo anterior, se pide la realización de un
 * programa en Java capaz de partir recursivamente un array de enteros en mitades hasta llegar a un
 * umbral configurable, a partir del cual se procederá de forma iterativa para que, una vez terminadas
 * las tareas de los hilos, el main() pueda imprimir la siguiente información:
 *
 * 1) La media total de los valores del array.
 * 2) La suma total de números del array.
 * 3) El menor número capicúa con más de dos dígitos (OPCIONAL).
 */
public class TareaForkJoin extends RecursiveTask<Boolean> {
    private static final int TOTAL = 100_000;
    private static final int LONGITUD = 50;

    private int a_Inicio = 0;
    private int a_Fin = 0;
    private int [] a_ArrayVector = null;

    public TareaForkJoin(int p_Inicio, int p_Fin) {
        this.a_Inicio = p_Inicio;
        this.a_Fin = p_Fin;
        if(this.a_ArrayVector == null) {
            this.crearArray();

        }
    }

    public static void main(String[] args) {

        int l_Inicio = 0;
        int l_Fin = TOTAL -1;

        int l_Acumulador = 0;
        boolean l_Resultado_Invoke= true;
        boolean l_Resultado_Join= true;
        long l_TiempoInicio = 0;
        ForkJoinPool l_Pool = new ForkJoinPool();

        System.out.println("Inicializando TareaForkJoin");



    }// Main

    public void crearArray(){
        int l_Contador = 0;
        a_ArrayVector = new int[TOTAL];
        for (l_Contador=0; l_Contador<TOTAL; l_Contador++) {
            a_ArrayVector[l_Contador] = l_Contador;
        }

    }
}
