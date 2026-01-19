public class Familia5
{

    public static final int NUMERO_HILOS = 3;   // Probar con 300 hilos...
    public static final int HASTA = 99;         // ...y 999_999 candidatos para ver los diferentes tiempos de ejecución.
    public static final int FAMILIA = 5;


    public static void main(String[] args)
    {

        ThreadPoolExecutor l_Executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(NUMERO_HILOS);
        ComprobarSiMultiplo5 l_Tarea1 = null;
        ComprobarSiDigitosMultiplo5 l_Tarea2 = null;
        List<ComprobarSiMultiplo5> l_ListaTareas1 = new ArrayList<ComprobarSiMultiplo5>();
        List<ComprobarSiDigitosMultiplo5> l_ListaTareas2 = new ArrayList<ComprobarSiDigitosMultiplo5>();
        List <Future<Boolean>> l_ListaResultados1 = null;
        List <Future<Boolean>> l_ListaResultados2= null;
        Future<Boolean> l_Resultado1 = null;
        Future<Boolean> l_Resultado2 = null;
        int l_Contador = 0;
        long l_TiempoInicial = System.currentTimeMillis();

        // Creamos las tareas (objetos de ambas clases instrumentales) y las añadimos a las listas de tareas respectivas.
        for (l_Contador = 0; l_Contador <= HASTA; l_Contador++)
        {
            l_Tarea1 = new ComprobarSiMultiplo5(l_Contador);
            l_ListaTareas1.add(l_Tarea1);
            l_Tarea2 = new ComprobarSiDigitosMultiplo5(l_Contador);
            l_ListaTareas2.add(l_Tarea2);
        }

        try
        {
            // Le decimos al gestor de tareas que las tareas de las colecciones ya son elegibles, recogemos los resultados en sendas colecciones, y apagamos el ejecutor.
            l_ListaResultados1 = l_Executor.invokeAll(l_ListaTareas1);
            l_ListaResultados2 = l_Executor.invokeAll(l_ListaTareas2);
            l_Executor.shutdown();

            // Recuperamos uno a uno los resultados de cada tarea acabada correctamente y los mostramos.
            for (l_Contador = 0; l_Contador < l_ListaResultados1.size(); l_Contador++)
            {
                l_Resultado1 = l_ListaResultados1.get(l_Contador);
                l_Resultado2 = l_ListaResultados2.get(l_Contador);
                try
                {
                    // Debido a que los resultados son Future, recuperamos su valor con get() para asegurarnos de que éstos ya existen.
                    // Si el número tiene un true en ambas listas, es un Familia5 y lo imprimimos.
                    if (l_Resultado1.get() && l_Resultado2.get())
                    {
                        System.out.println("> Miembro de Familia" + FAMILIA + ": " + l_Contador);
                    }
                }
                catch (InterruptedException | ExecutionException p_Excepcion)
                {
                    System.out.println("ERROR: Ha fallado un get() con error: " + p_Excepcion);
                }
            }
        }

        catch (InterruptedException p_Excepcion)
        {
            System.out.println("ERROR: Ha fallado el invoke() con error: " + p_Excepcion);
        }

        // Imprimir el tiempo de ejecución para comprobar rendimiento en función del número de candidatos y de hilos.
        System.out.println("Tiempo de ejecución: " + (System.currentTimeMillis()-l_TiempoInicial) + "ms\r");

    }   // main()


}   // Familia5.



class ComprobarSiMultiplo5 implements Callable<Boolean>
{

    private int a_Candidato;

    // Constructor que asigna los valores pasados por parámetro a los atributos de la clase.
    public ComprobarSiMultiplo5(int p_Candidato)
    {
        this.a_Candidato = p_Candidato;
    }   // ComprobarSiMultiplo5()

    // Sobrecarga del método call() por usar la interfaz Callable. Es aquí donde se realiza el trabajo de la tarea.
    @Override
    public Boolean call() throws Exception
    {
        return ((a_Candidato % Familia5.FAMILIA) == 0);
    }   // call()

}   // ComprobarSiMultiplo5.



class ComprobarSiDigitosMultiplo5 implements Callable<Boolean>
{

    private int a_Candidato;

    // Constructor que asigna los valores pasados por parámetro a los atributos de la clase.
    public ComprobarSiDigitosMultiplo5(int p_Candidato)
    {
        this.a_Candidato = p_Candidato;
    }   // ComprobarSiDigitosMultiplo5()

    // Sobrecarga del método call() por usar la interfaz Callable. Es aquí donde se realiza el trabajo de la tarea.
    @Override
    public Boolean call() throws Exception
    {
        int l_Suma = 0;

        // Sumamos los dígitos del número.
        do
        {
            l_Suma += a_Candidato % 10;
            a_Candidato = a_Candidato / 10;
        }
        while (a_Candidato > 0);

        return ((l_Suma % Familia5.FAMILIA) == 0);
    }   // call()

}   // ComprobarSiDigitosMultiplo5.