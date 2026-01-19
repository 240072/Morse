package com.sanalberto.jcjm;



import java.util.*;
import java.util.concurrent.*;


/****************************************************************************************************************************************
 *   APLICACIÓN: "MultiplicaLista"                                                                                                      *
 ****************************************************************************************************************************************
 *   PROGRAMACIÓN DE SERVICIOS Y PROCESOS 2DAM  -  Eclipse IDE for Java Developers v2021-09 (4.21.0)                                    *
 ****************************************************************************************************************************************
 *   @author  S.García                                                                                                                  *
 *   @version 3.2 - Corrección de errores.                                                                                              *
 *            3.1 - Transformada de Callable a Runnable sin Future.                                                                     *
 *            3.0 - Eliminado estatismo.                                                                                                *
 *            2.0 - Mejoras en la codificación y comentarios.                                                                           *
 *            1.0 - Versión inicial del algoritmo.                                                                                      *
 *   @since   30SEP2025                                                                                                                 *
 *            07OCT2024                                                                                                                 *
 *            29OCT2024                                                                                                                 *
 *            27OCT2023                                                                                                                 *
 *            06OCT2021                                                                                                                 *
 ****************************************************************************************************************************************
 ****************************************************************************************************************************************
 *   COMENTARIOS:                                                                                                                       *
 *        - Se trata del ejemplo MultiplicaLista pero implementando "Runnable" en vz de "Callable".                                     *
 *        - Ejemplo básico de ThreadPoolExecutor, Executors y transformación de Callable en Runnable() sin Future.                      *
 *        - Genera tantas multiplicaciones de números aleatorios como se le indique y las ejecuta en paralelo.                          *
 *        - El uso de la clase anidada permite la visibilidad del atributo de la clase base vía "herencia implícita".                   *
 ****************************************************************************************************************************************/
public class MultiplicaLista
{

    public static final int NUMERO_HILOS = 3;
    public static final int NUMERO_MULTIPLICACIONES = 10;

    private List<Integer> a_ListaResultados =  new ArrayList<Integer>();   // Atributo para almacenar los valores que no podemos retornar.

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
            a_ListaResultados.add(a_Operando1 * a_Operando2);
        }   // run()

    }   // Multiplicacion.


    public static void main(String[] args)
    {

        MultiplicaLista l_Aplicacion = new MultiplicaLista();
        ExecutorService l_Executor =  Executors.newFixedThreadPool(NUMERO_HILOS);
        Multiplicacion l_Tarea = null;
        List<Callable<Object>> l_ListaTareas = new ArrayList<Callable<Object>>();
        Integer l_Resultado = null;
        int l_Contador = 0;

        // Creamos las tareas (objetos de clase Multiplicación) y las añadimos a la colección.
        for (l_Contador = 0; l_Contador < NUMERO_MULTIPLICACIONES; l_Contador++)
        {
            // Evitamos generar ceros para ver si se ejecutan todas las tareas y que no haya mabiguedad con los resultados cero.
            l_Tarea = l_Aplicacion.new Multiplicacion( (int)((Math.random()*10)+1), (int)((Math.random()*10)+1) );
            l_ListaTareas.add(Executors.callable(l_Tarea));
        }

        try
        {

            // Le indicamos al gestor de tareas que las tareas de la colección ya son elegibles, recogemos los resultados en otra colección, y apagamos el ejecutor.
            l_Executor.invokeAll(l_ListaTareas);
            l_Executor.shutdown();

            // Recuperamos uno a uno los resultados de cada tarea acabada correctamente y los mostramos.
            for (l_Contador = 0; l_Contador < l_Aplicacion.a_ListaResultados.size(); l_Contador++)
                System.out.println("El resultado de la multiplicación " + (l_Contador+1) + " es: " + l_Aplicacion.a_ListaResultados.get(l_Contador) );

        }
        catch (InterruptedException p_Excepcion)
        {
            System.out.println("ERROR: Ha fallado el invokeAll() con error: " + p_Excepcion);
        }

    }   // main()

}   // MultiplicaLista