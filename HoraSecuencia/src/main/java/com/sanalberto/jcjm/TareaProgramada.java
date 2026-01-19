package com.sanalberto.jcjm;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;



/****************************************************************************************************************************************
 *   APLICACIÓN: "TareaProgramada"                                                                                                      *
 ****************************************************************************************************************************************
 *   PROGRAMACIÓN DE SERVICIOS Y PROCESOS 2DAM  -  Eclipse IDE for Java Developers v2021-09 (4.21.0)                                    *
 ****************************************************************************************************************************************
 *   @author  S.García                                                                                                                  *
 *   @version 2.1 - Mejoras en la legibilidad de la impresión por pantalla y en los comentarios.                                        *
 *            2.0 - Mejoras en la codificación y en los comentarios.                                                                    *
 *            1.0 - Versión inicial del algoritmo.                                                                                      *
 *   @since   18OCT2025                                                                                                                 *
 *            27OCT2021                                                                                                                 *
 *            22OCT2021                                                                                                                 *
 ****************************************************************************************************************************************
 *   COMENTARIOS:                                                                                                                       *
 *        - Lanza una tarea con retraso inicial de 2 segundos, y la repite cada 3 segundos durante 10 segundos.                         *
 *        - Ejemplo básico de scheduledThreadPoolExecutor, Executors y Runnable().                                                      *
 *        - Una tarea se ejecuta cada 3 segundos con una pausa inicial de 2 segundos mostrando la hora del sistema.                     *
 ****************************************************************************************************************************************/
public class TareaProgramada {

    // Toudos los valores de tiempo están en segundos.
    private static final int NUMERO_HILOS = 3;   // Tantos hilos como tareas DIFERENTES vayamos a enviar al ejecutor.
    private static final int DURACION_EJECUTOR = 15;   // Tantos hilos como tareas DIFERENTES vayamos a enviar al ejecutor.
    private static final int PAUSA_INICIAL_HORA = 2;   // Tantos hilos como tareas DIFERENTES vayamos a enviar al ejecutor.
    private static final int PAUSA_REPETICION_HORA = 3;   // Tantos hilos como tareas DIFERENTES vayamos a enviar al ejecutor.
    private static final int PAUSA_INICIAL_SECUENCIA = 0;   // Tantos hilos como tareas DIFERENTES vayamos a enviar al ejecutor.
    private static final int PAUSA_REPETICION_SECUENCIA = 1;
    private static final int PAUSA_INICIAL_IMPRESOR = 0;
    private static final int PAUSA_REPETICION_IMPRESOR = 1;


    // Objeto "Runnable".
    class Tarea implements Runnable {

        @Override
        public void run() {
            Calendar l_Calendario = new GregorianCalendar();
            System.out.println("+ Hora ejecución tarea: " + l_Calendario.get(Calendar.HOUR_OF_DAY) + ":" +
                    l_Calendario.get(Calendar.MINUTE) + ":" + l_Calendario.get(Calendar.SECOND));
            // try {  Thread.sleep(50_000);  } catch (InterruptedException p_Excepcion) {  System.out.println("ERROR: Ha fallado el sleep() de una tarea: " + p_Excepcion);  }    // Simulamos una tarea pesada cuya ejecución dura 50s.
            System.out.println("  Ejecución de tarea acabada.\r");
        }   // run()

    }   // Tarea

    volatile Buzon a_Buzon = new Buzon();

    public static void main(final String... args) throws InterruptedException, ExecutionException {

        TareaProgramada l_Aplicacion = new TareaProgramada();
        // Mostrar la hora en la que empieza a ejecutarse el main().
        Calendar l_Calendario = new GregorianCalendar();
        System.out.println("- Inicio main(): " + l_Calendario.get(Calendar.HOUR_OF_DAY) + ":" + l_Calendario.get(Calendar.MINUTE) +
                ":" + l_Calendario.get(Calendar.SECOND) + "\r");

        // Crear un pool de tantos hilos como tareas DIFERENTES a ejecutar.
        final ScheduledExecutorService l_EjecutorPlan = Executors.newScheduledThreadPool(NUMERO_HILOS);

        // Crear un objeto Runnable.
        final Runnable l_TareaHora = new Hora(l_Aplicacion.a_Buzon);
        final Runnable l_TareaSecuencia = new Secuencia(l_Aplicacion.a_Buzon);
        final Runnable l_TareaImpresor = new Impresor(l_Aplicacion.a_Buzon);

        // Programa el ejecutor, se inicia a los 2 segundos y después se va ejecutando cada 3 segundos.
        l_EjecutorPlan.scheduleWithFixedDelay(l_TareaHora, PAUSA_INICIAL_HORA, PAUSA_REPETICION_HORA, TimeUnit.SECONDS);
        l_EjecutorPlan.scheduleWithFixedDelay(l_TareaSecuencia, PAUSA_INICIAL_SECUENCIA, PAUSA_REPETICION_SECUENCIA, TimeUnit.SECONDS);
        l_EjecutorPlan.scheduleWithFixedDelay(l_TareaImpresor, PAUSA_INICIAL_IMPRESOR, PAUSA_REPETICION_IMPRESOR, TimeUnit.SECONDS);

        // Indicar al ejecutor que espere 10 segundos si recibe la orden de terminar inmediatamente.
        try {
            l_EjecutorPlan.awaitTermination(DURACION_EJECUTOR, TimeUnit.SECONDS);
        } catch (InterruptedException p_Excepcion) {
            System.out.println("ERROR: Ha fallado el awaitTermination() del main(): " + p_Excepcion);
        }

        // Terminar inmediatamente: no se admiten nuevas tareas, y se finalizan las que aún estén en ejecución.
        l_EjecutorPlan.shutdownNow();

        // Refrescar el calendario e imprimir la hora de finalización del main().
        l_Calendario = new GregorianCalendar();
        System.out.println("- Fin main(): " + l_Calendario.get(Calendar.HOUR_OF_DAY) + ":" + l_Calendario.get(Calendar.MINUTE) +
                ":" + l_Calendario.get(Calendar.SECOND));

    }  // main()

}   // TareaProgramada
class Hora implements Runnable {
    Buzon a_Buzon = null;

    public Hora(Buzon p_Buzon) {
        a_Buzon = p_Buzon;
    }

    @Override
    public void run() {
        DateTimeFormatter l_TiempoFormateado = DateTimeFormatter.ofPattern("hh:mm:ss");
        a_Buzon.setHora(l_TiempoFormateado.format(LocalDateTime.now()));
    }
}

class Secuencia implements Runnable {
    Buzon a_Buzon = null;
    private int a_Secuencia = 0;

    public Secuencia(Buzon p_Buzon) {
        a_Buzon = p_Buzon;
    }

    @Override
    public void run() {
        a_Buzon.setSecuencia(++a_Secuencia);
    }
}

class Impresor implements Runnable {
    Buzon a_Buzon = null;

    public Impresor(Buzon p_Buzon) {
        a_Buzon = p_Buzon;
    }

    @Override
    public void run() {
        System.out.println("Hora: " + a_Buzon.getHora());
        System.out.println("Secuencia: " + a_Buzon.getSecuencia());
    }
}



