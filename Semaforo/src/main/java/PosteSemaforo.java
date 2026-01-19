import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/**********************************************************************************************************************************************
 *   APLICACIÓN: "PosteSemaforo"                                                                                                              *
 **********************************************************************************************************************************************
 *   PROGRAMACIÓN DE SERVICIOS Y PROCESOS 2DAM  -  IntelliJ IDEA 2022.2.2 (Community Edition)                                                 *
 **********************************************************************************************************************************************
 *   @author  Santiago García                                                                                                                 *
 *   @version 2.0aβ - Corregidos errores de la versión αlfa.                                                                                  *
 *            2.0aα - Introducida agregación roles maestro/esclavo. Con error de desincronía para arreglar. Variante callable.                *
 *            1.0a - Versión inicial del algoritmo. Variante callable.                                                                        *
 *   @since   26DEC2024                                                                                                                       *
 *            11DEC2024                                                                                                                       *
 *            28NOV2022                                                                                                                       *
 **********************************************************************************************************************************************
 *   COMENTARIOS:                                                                                                                             *
 *        - Ejemplo sencillo de uso de la clase Semaphore para sincronizar dos procesos.                                                      *                                                  *
 *        - La aplicación reproduce el funcionamiento de un semáforo para dos calles que se cortan. Alterna el paso entre ambas y va poniendo *
 *          el semáforo rojo en ambar antes de cada cambio a verde.                                                                           *
 **********************************************************************************************************************************************/
public class PosteSemaforo
{

    public static void main(String[] args)
    {
        ExecutorService l_Ejecutor = (ExecutorService) Executors.newFixedThreadPool(10);   // Pool de tareas concurrentes.
        Semaforo l_TareaSemaforo1 = null;    // Semáforo de la calle 1.
        Semaforo l_TareaSemaforo2 = null;    // Semáforo de la calle 2.
        ArrayList<Semaforo> l_ListaTareas= new ArrayList<Semaforo>();   // Lista de tareas para cada cambio de estado del semáforo.

              /* 1er ERROR DE LA α CORREGIDO
               * La iteración sin fin debe ser de cada una de las dos tareas lanzadas.
               * Si la ponemos en el main() lo que hacemos es lanzar un número infinito de tareas que
               * no pueden controlarse únicamente con un semáforo.

              while (true)   // Bucle sin fin. No esperamos a que se completen las tareas lanzadas.
                {

                */

        // Creamos una tarea para el semáforo de cada calle y las añadimos a la lista.
        l_TareaSemaforo1 = new Semaforo(Semaforo.IZQUIERDA);
        l_ListaTareas.add(l_TareaSemaforo1);
        l_TareaSemaforo2 = new Semaforo(Semaforo.DERECHA);
        l_ListaTareas.add(l_TareaSemaforo2);

        // Le decimos al sistema operativo que tiene tareas listas para ejecutar.
        try   {
            l_Ejecutor.invokeAll(l_ListaTareas);
        }
        catch (InterruptedException p_Excepcion)
        {
            System.out.println("ERROR: Ha fallado el invokeALL() del main().");
        }

                /* 1er ERROR DE LA α CORREGIDO (continuación)

                }   // while(true)

                */

    }   // main()

}   // PosteSemaforo



/****************************************************************************************************************************************
 *   CLASE: "Semaforo"                                                                                                                  *
 ****************************************************************************************************************************************
 *   @author  S.García                                                                                                                  *
 *   @version 1.0 - Versión inicial de la clase.                                                                                        *
 *   @since   28NOV2022                                                                                                                 *
 ****************************************************************************************************************************************
 *   COMENTARIOS:                                                                                                                       *
 *        - Implementa los dos roles del semáforo mediante "agregación de roles".                                                       *
 ****************************************************************************************************************************************/
class Semaforo implements Callable<Integer>
{

    // Constantes de clase.
    private static final int ESTADOS_SEMAFORO = 4;
    private static final int MIN_ESPERA_SEMAFORO = 3;
    private static final int MAX_ESPERA_SEMAFORO = 5;
    public static final String IZQUIERDA = "IZQ";
    public static final String DERECHA = "DER";
    public static volatile boolean a_TurnoMaster = true;

    // Atributos de clase.
    private static Semaphore a_Bloqueo = new Semaphore(0);   // Iniciamos el semáforo a 0 para forzar entrada proceso master.
    private static int a_EstadoSemaforo = 0;
    private String a_LadoSemaforo = null;


    // Constructor de la clase.
    public Semaforo (String p_LadoSemaforo)
    {
        a_LadoSemaforo = p_LadoSemaforo;
    }


    @Override
    public Integer call()
    {
        int l_EsperaAleatoria = 0;
        int l_ErrorLevel = 0;

        /* 1er ERROR DE LA α CORREGIDO
         * Trasladamos aquí el bucle infinito que estaba erróneamente en el main() de la αlfa (ver 2ª corrección más abajo).
         */
        while (l_ErrorLevel == 0 ) {

            l_EsperaAleatoria = (int) (Math.random() * (MAX_ESPERA_SEMAFORO - MIN_ESPERA_SEMAFORO + 1) + MIN_ESPERA_SEMAFORO);

            /* .-~*´¨¯¨`*·~-. INICIO SECCIÓN CRÍTICA MAESTRO .-~*´¨¯¨`*·~-. */

            // Dibujar el estado de los semáforos en función de su estado.
            if (a_LadoSemaforo.equals(IZQUIERDA) && a_TurnoMaster)   // Si el rol del proceso es el de semáforo "maestro".
            {
                do {
                    try{
                        a_Bloqueo.acquire(1);
                    }
                }
                a_EstadoSemaforo = ++a_EstadoSemaforo % ESTADOS_SEMAFORO;  // Generar siguiente estado semáforo.
                System.out.println("+-I-+");

                // Tratar el nuevo estado del semáforo.
                switch (a_EstadoSemaforo) {
                    case 0:
                        System.out.println("| * |");
                        System.out.println("| O |");
                        System.out.println("| O |");
                        break;
                    case 1:
                        System.out.println("| * |");
                        System.out.println("| O |");
                        System.out.println("| O |");
                        break;
                    case 2:
                        System.out.println("| O |");
                        System.out.println("| O |");
                        System.out.println("| * |");
                        break;
                    case 3:
                        System.out.println("| O |");
                        System.out.println("| * |");
                        System.out.println("| O |");
                        break;
                    default:
                        l_ErrorLevel = 11;
                        System.out.println("ERROR: estado de semáforo " + a_EstadoSemaforo + " no definido.");
                }

                System.out.println("+-I-+\r");

                a_Bloqueo.release(1);   // Devolvemos 1 token al semáforo para que el siguiente proceso en espera pueda entrar en la sección crítica.

                /* .-~*´¨¯¨`*·~-. FIN SECCIÓN CRÍTICA MAESTRO .-~*´¨¯¨`*·~-. */

                // Hacemos una pausa aleatoria para simular el comportamiento de la red semafórica.
                try {
                    TimeUnit.SECONDS.sleep(l_EsperaAleatoria);
                } catch (InterruptedException p_Excepcion) {
                    l_ErrorLevel = 12;
                    System.out.println("ERROR: No se puede hacer sleep() en el semáforo maestro.");
                }
                a_TurnoMaster = false;

            } else   // Si el rol del proceso es el de semáforo "esclavo".
            {
                if (!a_TurnoMaster) {
                    /* .-~*´¨¯¨`*·~-. INICIO SECCIÓN CRÍTICA ESCLAVO .-~*´¨¯¨`*·~-. */

                    do {
                        try {
                            a_Bloqueo.acquire(1);   // Intentamos obtener 1 token del semáforo para poder continuar la ejecución.
                        } catch (InterruptedException p_Excepcion) {
                            l_ErrorLevel = 22;
                            System.out.println("ERROR: No se puede ejecutar el acquire() del call() en el esclavo.");
                        }
                    }
                    while (l_ErrorLevel != 0);    // Insistir ante un fallo en la ejecución de acquire.


                    System.out.println("+-D-+");

                    // Tratar el nuevo estado del semáforo.
                    switch (a_EstadoSemaforo) {
                        case 0:
                            System.out.println("| O |");
                            System.out.println("| O |");
                            System.out.println("| * |");
                            break;
                        case 1:
                            System.out.println("| O |");
                            System.out.println("| * |");
                            System.out.println("| O |");
                            break;
                        case 2:
                            System.out.println("| * |");
                            System.out.println("| O |");
                            System.out.println("| O |");
                            break;
                        case 3:
                            System.out.println("| * |");
                            System.out.println("| O |");
                            System.out.println("| O |");
                            break;
                        default:
                            l_ErrorLevel = 21;
                            System.out.println("ERROR: estado de semáforo " + a_EstadoSemaforo + "no definido.");
                    }


                    System.out.println("+-D-+");
                    System.out.println("Estado: " + a_EstadoSemaforo + ", Espera: " + l_EsperaAleatoria + "s\n");

                }

                /* .-~*´¨¯¨`*·~-. FIN SECCIÓN CRÍTICA ESCLAVO .-~*´¨¯¨`*·~-. */

            }

        } a_TurnoMaster = true;
        /* 2º ERROR DE LA α CORREGIDO
         * Al haber cambiado de lugar el bucle infinito del main() al compute(), el return
         * se ha convertido en "unreachable code" y hay que eliminarlo.
         * Entonces, ¿no sería mejor runnable que callable?
         * Para evitar la transformación a callable, modificamos el bucle para que acabe
         * en caso de error.
         */

        System.out.println("ERROR: Se ha producido un error crítico. ErrorLevel: " + l_ErrorLevel);

        return (l_ErrorLevel);   // Al haber empleado callable, tenemos que devolver algún valor. Aprovechamos para retornar el errorlevel de la función.



    }   // call()

}   // Semaforo