import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;


/****************************************************************************************************************************************
 *   APLICACIÓN: "MaximoForkJoin"                                                                                                       *
 ****************************************************************************************************************************************
 *   PROGRAMACIÓN DE SERVICIOS Y PROCESOS 2DAM  -  Eclipse IDE for Java Developers v2021-09 (4.21.0)                                    *
 ****************************************************************************************************************************************
 *   @author  S.García                                                                                                                  *
 *   @version 1.2 - Mejoras en la gestión del valor máximo dummy del array. Cálculo del tiempo de proceso.                              *
1.1 - Mejoras en la codificación y en los comentarios.                                                                    *
 *            1.0 - Versión inicial del algoritmo.                                                                                      *
 *   @since   13NOV2024                                                                                                                 *
 *            03NOV2023                                                                                                                 *
 *            29OCT2021                                                                                                                 *
 ****************************************************************************************************************************************
 *   COMENTARIOS:                                                                                                                       *
 *      - Busca el valor máximo dentro de un array, de forma recursiva hasta un determinado umbral, y luego de forma iterativa.         *
 *      - El máximo se inserta siempre en la misma posición del array para que, independientemente del umbral fijado,                   *
 *        no influya en el tiempo de búsqueda.                                                                                          *
 *      - Versión RÁPIDA al no hacer uso de estatismo para el array.                                                                    *
 ****************************************************************************************************************************************/
class MaximoForkJoin extends RecursiveTask<Short>
{
    // private static final int UMBRAL = 10_000;     // Umbral alternativo para pruebas.
    private static final int UMBRAL = 10_000_000;
    private static final int LONGITUD_ARRAY = 100_000_000;   // Longitud del array de enteros.
    private static final int MAX_VALOR = 1_000;   // Valor máximo que tomarán los valores aleatorios del array.
    private static final int DUMMY_MAX_VALOR = 9_999;   // Valor del máximo "inyectado" en el array.
    private static double POS_REL_MAX_VALOR = 0.9d;   // Posición relativa del máximo "inyectado" dentro del array.

    private short[] a_Vector = null;   // Vector a procesar.
    private int a_Inicio = 0;   // Posición inicial del vector en cada iteración/recursión.
    private int a_Fin = 0;   // Posición final del vector en cada iteración/recursión.


    public MaximoForkJoin() { }


    public MaximoForkJoin(short[] p_Vector, int p_Inicio, int p_Fin)
    {
        this.a_Vector = p_Vector;
        this.a_Inicio = p_Inicio;
        this.a_Fin = p_Fin;
    }   // MaximoForkJoin()


    public static void main(String[] args)
    {
        MaximoForkJoin l_Tarea = new MaximoForkJoin();
        short[] l_Data = l_Tarea.crearArray(LONGITUD_ARRAY);
        int l_Inicio = 0;
        int l_Fin = l_Data.length;
        int l_ResultadoInvoke = 0;
        int l_ResultadoJoin = 0;
        ForkJoinPool l_Pool = new ForkJoinPool();
        long l_TiempoInicio = 0;

        // Creamos la tarea.
        l_Tarea = new MaximoForkJoin(l_Data, l_Inicio, l_Fin);

        // Guardamos el tiempo inicial antes de lanzar la tarea.
        l_TiempoInicio = System.currentTimeMillis();

        // Forma de lanzar la tarea si NO necesitamos que el hilo main() siga activo.
        // Este tipo de lanzamiento no requiere join().
        l_ResultadoInvoke = l_Pool.invoke(l_Tarea);

        // Forma de lanzar la tarea si queremos que le hilo main() siga activo. Requiere fork().
        l_Tarea.fork();

        /*
         * Cualquier procesamiento en paralelo con la búsqueda iría aquí
         * si la tarea se lanzó con fork().
         */

        // Obtención del resultado "join".  Solo necesario en caso de fork().
        l_ResultadoJoin = l_Tarea.join();

        // Impresión de resultados.
        System.out.println("Milisegundos empleados: " + (System.currentTimeMillis() - l_TiempoInicio));
        System.out.println("El máximo según ‘invoke’ es: " + l_ResultadoInvoke);
        System.out.println("Coincide con el máximo según ‘join’ que es: " + l_ResultadoJoin);

    }   // main()


    private short getMaxRec()     // Ejecución recursiva.
    {
        int l_Medio = ( (a_Inicio + a_Fin) / 2 ) + 1;
        MaximoForkJoin l_Tarea1 = new MaximoForkJoin(a_Vector, a_Inicio, l_Medio);;
        MaximoForkJoin l_Tarea2 = new MaximoForkJoin(a_Vector, l_Medio, a_Fin);

        // No tratamos el caso trivial pues cortaremos la recursividad en el UMBRAL.
        l_Tarea1.fork();
        l_Tarea2.fork();

        return ( (short) Math.max(l_Tarea1.join(), l_Tarea2.join()) );
    }   // getMaxRec()


    private short getMaxSec()     // Ejecución secuencial/iterativa.
    {
        short l_Max = a_Vector[a_Inicio];
        int l_Contador = 0;

        // Realizamos la búsqueda de forma iterativa quedándonos con el valor mayor.
        for (l_Contador = a_Inicio+1; l_Contador < a_Fin; l_Contador++)
            if (a_Vector[l_Contador] > l_Max) l_Max = a_Vector[l_Contador];

        return (l_Max);
    }   // getMaxSec()


    @Override
    protected Short compute()     // Llamado por invoke() e invokeAll().
    {
        Short l_Retorno = 0;

        // Decisión sobre la estrategia de la parte que aún queda por calcular.
        if( (a_Fin - a_Inicio) <= UMBRAL ) l_Retorno = getMaxSec();   // Ejecución secuencial/iterativa.
        else l_Retorno = getMaxRec();   // Ejecución recursiva.

        return (l_Retorno);
    }   // compute()


    private short[] crearArray(int p_Longitud)
    {
        short[] l_Array = new short[p_Longitud];
        int l_Contador = 0;

        // Rellenamos el vector con enteros aleatorios.
        for (l_Contador = 0; l_Contador < p_Longitud; l_Contador++)
        {
            // Decide un lugar fijo donde insertar el máximo para que
            // el tiempo de cada búsqueda en concreto no dependa de dónde esté.
            if ( l_Contador == ( (short)(p_Longitud*POS_REL_MAX_VALOR) ) )  l_Array[l_Contador] = DUMMY_MAX_VALOR;
            else l_Array[l_Contador] = (short) (MAX_VALOR * Math.random());
        }

        return (l_Array);
    }   // crearArray()

}   // MaximoForkJoin