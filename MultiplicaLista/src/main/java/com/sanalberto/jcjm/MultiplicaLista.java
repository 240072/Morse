package com.sanalberto.jcjm;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;


/****************************************************************************************************************************************
 *   APLICACIÓN: "MultiplicaLista"                                                                                                      *
 ****************************************************************************************************************************************
 *   PROGRAMACIÓN DE SERVICIOS Y PROCESOS 2DAM  -  Eclipse IDE for Java Developers v2021-09 (4.21.0)                                    *
 ****************************************************************************************************************************************
 *   @author  S.García                                                                                                                  *
 *   @version 3.2.1b - Reintroducido el wrapper Future. Solucionado problema colisiones insertar lista reultados.                       *
 *            3.2 - Corrección de errores.                                                                                              *
 *            3.1 - Transformada de Callable a Runnable sin Future.                                                                     *
 *            3.0 - Eliminado estatismo.                                                                                                *
 *            2.0 - Mejoras en la codificación y comentarios.                                                                           *
 *            1.0 - Versión inicial del algoritmo.                                                                                      *
 *   @since   01OCT2025                                                                                                                 *
 *            30SEP2025                                                                                                                 *
 *            07OCT2024                                                                                                                 *
 *            29OCT2024                                                                                                                 *
 *            27OCT2023                                                                                                                 *
 *            06OCT2021                                                                                                                 *
 ****************************************************************************************************************************************
 *   COMENTARIOS:                                                                                                                       *
 *        - Se trata del ejemplo MultiplicaLista pero implementando "Runnable" en vez de "Callable".                                    *
 *        - Ejemplo básico de ThreadPoolExecutor, Executors y transformación de Callable en Runnable() con Future.                      *
 *        - Genera tantas multiplicaciones de números aleatorios como se le indique y las ejecuta en paralelo.                          *
 *        - El uso de la clase anidada permite la visibilidad del atributo de la clase base vía "herencia implícita".                   *
 ****************************************************************************************************************************************/
class MultiplicaLista
{

    public static final int NUMERO_HILOS = 4;
    public static final int NUMERO_MULTIPLICACIONES = 20;

    // private List<Integer> a_ListaResultados =  new ArrayList<Integer>();   // Atributo para almacenar los valores que no podemos retornar.
    private volatile CopyOnWriteArrayList<Integer> a_ListaResultados = new CopyOnWriteArrayList<Integer>(); // Si hay Future necesita que sea CopyOnWriteArrau

    private class Multiplicacion implements Runnable
    {

        private int a_Operando1;
        private int a_Operando2;

        // Constructor que asigna los valores pasados por parámetro a los atributos de la clase.
        public Multiplicacion(int p_Operando1, int p_Operando2)
        {
            this.a_Operando1 = p_Operando1;
            this.a_Operando2 = p_Operando2;
        }   // Multiplicacion()

        // Sobrecarga del método call() por usar la interfaz Callable. Es aquí donde se realiza el trabajo de la tarea.
        @Override
        public void run()
        {
            a_ListaResultados.add(a_Operando1*a_Operando2);   // Añadir a la lista de resultados.
        }   // run()

    }   // Multiplicacion.


    public static void main(String[] args)
    {

        MultiplicaLista l_Aplicacion = new MultiplicaLista();
        ExecutorService l_Executor =  Executors.newFixedThreadPool(NUMERO_HILOS);
        Multiplicacion l_Tarea = null;
        Future<?> l_Resultado = null;
        List<Future<?>> l_ListaControlFinalizacion = new ArrayList<Future<?>>();
        int l_Contador = 0;

        // Creamos las tareas (objetos de clase Multiplicación) y las añadimos a la colección.
        for (l_Contador = 0; l_Contador < NUMERO_MULTIPLICACIONES; l_Contador++)
        {
            // Evitamos generar ceros para ver si se ejecutan todas las tareas y que no haya mabiguedad con los resultados cero.
            l_Tarea = l_Aplicacion.new Multiplicacion( (int)((Math.random()*10)+1), (int)((Math.random()*10)+1) );
            l_Resultado = l_Executor.submit(l_Tarea);
            l_ListaControlFinalizacion.add(l_Resultado);
        }

        l_Executor.shutdown();   // Indicarle al ejecutor que no acepte más tareas.

        // Esperamos hasta que todas lastareas hayan terminado.
        for (Future<?> l_Future : l_ListaControlFinalizacion)
        {
            try   {
                l_Future.get();
            }
            catch (ExecutionException | InterruptedException p_Excepcion)
            {
                System.out.println("ERRROR: Ha fallado el get() de un Future con error:" +  p_Excepcion);
            }
        }

        // Recuperamos uno a uno los resultados de cada tarea acabada correctamente y los mostramos.
        for (l_Contador = 0; l_Contador < l_Aplicacion.a_ListaResultados.size(); l_Contador++)
            try
            {
                System.out.println("El resultado de la multiplicación " + (l_Contador+1) + " es: " + l_Aplicacion.a_ListaResultados.get(l_Contador) );
            }
            catch (Exception p_Excepcion)
            {
                System.out.println("ERROR: Ha fallado el get() de un Future() con error: " + p_Excepcion);
            }

    }   // main()

}   // MultiplicaLista
