/*El objetivo de este trabajo es practicar la programación paralela mediante el uso de cualquiera de los
 frameworks vistos hasta el momento en clase a excepción del ScheduledThreadPoolExecutor, y la
 sincronización de procesos mediante semáforos.

 La aplicación consistirá de dos tareas que se ejecutarán en paralelo con el objetivo de traducir un
 texto a código Morse con las siguientes directivas de diseño:

 1) El texto a traducir estará en una constante de tipo String definida en la clase principal.
 2) Cada proceso será un hilo de una clase diferente a la principal.
 3) La traducción se hará palabra a palabra (grupos de caracteres separados por espacios).
 4) La cadencia de traducción debe ser de 1 palabra cada 2 segundos.
 5) El proceso “Productor” tomará las palabras del texto y las irá colocando en un buffer de
 intercambio con el proceso “Consumidor”.
 6) El proceso “Consumidor” tomará la palabra del buffer de intercambio, traducirá cada una de
 sus letras a código morse, imprimirá por pantalla el resultado, y reproducirá (mediante la
 librería suministrada1

 ) el audio correspondiente. Las letras con tildes, diéresis, etc, se
 traducirán a Morse según su letra base (p.e. Á→A, Ö→O, Î→I). Los caracteres no definidos
 en la codificación Morse2

 , se obviarán.

 7) Los procesos “Productor” y “Consumidor” deberán sincronizarse mediante el uso de la clase
 Semaphore, usando cualquiera de las técnicas vistas en clase.
 */


import java.util.ArrayList;
import java.util.concurrent.*;

public class TraductorMorse {
    public static final String TEXTO =
            (" " +   // Para que cuente bien las ocurrencias de la primera palabra, el TEXTO debe comenzar por un espacio en blanco.
                    "En un lugar de la Mancha de cuyo nombre no quiero acordarme, no ha mucho tiempo que vivía un hidalgo de " +
                    "los de lanza en astillero, adarga antigua, rocín flaco y galgo corredor. Una olla de algo más vaca que carnero, "+
                    "salpicón las más noches, duelos y quebrantos los sábados, lentejas los viernes, algún palomino de añadidura los " +
                    "domingos, consumían las tres partes de su hacienda. El resto della concluían sayo de velarte, calzas de velludo " +
                    "para las fiestas con sus pantuflos de lo mismo, los días de entre semana se honraba con su vellori de lo más fino. " +
                    "Tenía en su casa una ama que pasaba de los cuarenta, y una sobrina que no llegaba a los veinte, y un mozo de campo " +
                    "y plaza, que así ensillaba el rocín como tomaba la podadera. Frisaba la edad de nuestro hidalgo con los cincuenta años, " +
                    "era de complexión recia, seco de carnes, enjuto de rostro; gran madrugador y amigo de la caza. Quieren decir que tenía el " +
                    "sobrenombre de Quijada o Quesada (que en esto hay alguna diferencia en los autores que deste caso escriben), aunque por " +
                    "conjeturas verosímiles se deja entender que se llama Quijana; pero esto importa poco a nuestro cuento; basta que en la " +
                    "narración dél no se salga un punto de la verdad. Es, pues, de saber, que este sobredicho hidalgo, los ratos que estaba " +
                    "ocioso (que eran los más del año) se daba a leer libros de caballerías con tanta afición y gusto, que olvidó casi de todo " +
                    "punto el ejercicio de la caza, y aun la administración de su hacienda; y llegó a tanto su curiosidad y desatino en esto, " +
                    "que vendió muchas hanegas de tierra de sembradura, para comprar libros de caballerías en que leer; y así llevó a su casa" +
                    "todos cuantos pudo haber dellos; y de todos ningunos le parecían tan bien como los que compuso el famoso Feliciano de " +
                    "Silva: porque la claridad de su prosa, y aquellas intrincadas razones suyas, le parecían de perlas; y más cuando llegaba " +
                    "a leer aquellos requiebros y cartas de desafío, donde en muchas partes hallaba escrito: la razón de la sinrazón que a mi " +
                    "razón se hace, de tal manera mi razón enflaquece, que con razón me quejo de la vuestra fermosura, y también cuando leía: " +
                    "los altos cielos que de vuestra divinidad divinamente con las estrellas se fortifican, y os hacen merecedora del " +
                    "merecimiento que merece la vuestra grandeza.").toUpperCase()   // Para evitar que distinga entre mayúsculas y minúsculas.
                    .replaceAll("[().,;:]", "");   // Para evitar que no detecte las palabras acompañadas de estos carácteres.

    public static final String[] TEXTO_PALABRAS = TEXTO.split(" ");
    public static final int NUMERO_HILOS = 2;
    public static final String TEXTO_ORIGINAL="".toUpperCase().trim().replaceAll(" +", " ");

    // Atributos de clase.
    volatile Buzon a_Buzon = new Buzon();   // Objeto para intercambio de mensajes.
    static void main() {

        ThreadPoolExecutor l_Executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(NUMERO_HILOS);
        Productor l_Tarea1 = new Productor(l_Aplicacion.aBuzon);    // Semáforo de la calle 1.
        Consumidor l_Tarea2 = new Consumidor(l_Aplicacion.aBuzon);    // Semáforo de la calle 2.

        l_Executor.execute(l_Tarea1);
        l_Executor.execute(l_Tarea2);

        l_Executor.shutdown();

    }   // main()

}   // TraductorMorse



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

    // Atributos estáticos de clase.
    private static Semaphore a_Bloqueo = new Semaphore(0);   // Iniciamos el semáforo a 0 para forzar entrada proceso master.
    private static int a_EstadoLucesSemaforos = 0;
    private String a_LadoSemaforo = null;


    // Constructor de la clase.
    public Semaforo (String p_LadoSemaforo)
    {
        a_LadoSemaforo = p_LadoSemaforo;
    }


    @Override
    public Integer call()
    {
        int l_EsperaAleatoria = (int)(Math.random()*(MAX_ESPERA_SEMAFORO-MIN_ESPERA_SEMAFORO+1)+MIN_ESPERA_SEMAFORO);
        Integer l_ErrorLevel = 1;   // Indica si la ejecución del call() ha ido bien (0) o si ha habido algún error (!=0).

        /* .-~*´¨¯¨`*·~-. INICIO SECCIÓN CRÍTICA MAESTRO .-~*´¨¯¨`*·~-. */

        // Dibujar el estado de los semáforos en función de su estado.
        if (a_LadoSemaforo.equals(IZQUIERDA))   // Si el proceso es el del semáforo maestro.
        {

            a_EstadoLucesSemaforos = ++a_EstadoLucesSemaforos % ESTADOS_SEMAFORO;  // Generar siguiente estado semáforo.
            System.out.println("Recogiendo palabra");

            // Tratar el nuevo estado del semáforo.
            switch (a_EstadoLucesSemaforos)
            {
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
                    l_ErrorLevel = 2;
                    System.out.println("ERROR: estado de semáforo " + a_EstadoLucesSemaforos + " no definido.");
            }

            System.out.println("+-I-+\r");

            /* .-~*´¨¯¨`*·~-. FIN SECCIÓN CRÍTICA MAESTRO .-~*´¨¯¨`*·~-. */

            a_Bloqueo.release(1);   // Devolvemos 1 token al semáforo para que el siguiente proceso en espera pueda entrar en la sección crítica.

            // Hacemos una pausa aleatoria para simular el comportamiento de la red semafórica.
            try   {
                TimeUnit.SECONDS.sleep(l_EsperaAleatoria);
            }
            catch (InterruptedException p_Excepcion)
            {
                l_ErrorLevel = 3;
                System.out.println("ERROR: No se puede hacer sleep() en el semáforo.");
            }

        }
        else   // Si el proceso es el del semáforo esclavo.
        {

            // Insistir ante un fallo en la ejecución de acquire.
            while (l_ErrorLevel != 0)
            {
                try   {
                    a_Bloqueo.acquire(1);   // Intentamos obtener 1 token del semáforo para poder continuar la ejecución.
                    l_ErrorLevel = 0;
                }
                catch (InterruptedException p_Excepcion)
                {
                    System.out.println("ERROR: No se puede ejecutar acquire() del call() en el esclavo.");
                }
            }

            /* .-~*´¨¯¨`*·~-. INICIO SECCIÓN CRÍTICA ESCLAVO .-~*´¨¯¨`*·~-. */

            System.out.println("+-D-+");

            // Tratar el nuevo estado del semáforo.
            switch (a_EstadoLucesSemaforos)
            {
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
                    l_ErrorLevel = 2;
                    System.out.println("ERROR: estado de semáforo " + a_EstadoLucesSemaforos + "no definido.");
            }
        }
        System.out.println("+-D-+");
        System.out.println("Estado: " + a_EstadoLucesSemaforos + ", Espera: " + l_EsperaAleatoria + "s\n");

        /* .-~*´¨¯¨`*·~-. FIN SECCIÓN CRÍTICA ESCLAVO .-~*´¨¯¨`*·~-. */

        return (l_ErrorLevel);   // Al haber empleado callable, tenemos que devolver algún valor. Aprovechamos para retornar el errorlevel de la función.
    }   // call()

}   // Semaforo

class Productor implements Runnable
{

    private Buzon a_Buzon = null;
    private String[] a_PalabrasTraducir = null;


    public  Productor(Buzon p_Buzon)
    {
        a_Buzon = p_Buzon;
        a_PalabrasTraducir = TraductorMorse.TEXTO_ORIGINAL.split("");
    }   //Productor()

    @Override
    public void run()
    {
        int l_Indice = 0;
        while(l_Indice<a_PalabrasTraducir.length){

            a_Buzon.adquirir(1);
            if (a_Buzon.getTurnoProductor())
            {
                a_Buzon.setPalabra(a_PalabrasTraducir[l_Indice++]);
                a_Buzon.CambioTurno();
            }
        a_Buzon.liberar(1);
        }


    }   //run()

}   // Buscador




class Traductor implements Runnable
{

    private Buzon a_Buzon = null;


    public Traductor (Buzon p_Buzon)
    {
        a_Buzon = p_Buzon;
    }   // Impresor()


    @Override
    public void run()
    {
        // Imprimimos por pantalla la información que hay en el Buzon.
        if (a_Buzon.getPalabraActual() != null)   // Si quedan palabras por procesar.
            System.out.println(a_Buzon.getPalabraActual() + ": " + a_Buzon.getOcurrenciasPalabraActual());
    }   // run()

}   // Impresor




class Buzon
{
    private String a_PalabraActual;
    private String a_PalabraTraducir = null;
    private Semaphore a_Semaforo = new Semaphore(0);
    private boolean a_TurnoProductor = true;

    public void adquirir(int p_Tokens)
    {
        try {
            a_Semaforo.acquire(p_Tokens);
        } catch (InterruptedException e) {
            System.out.println("ERROR en el Consumidor");;
        }
    }
    public void liberar(int p_Tokens)
    {
        a_Semaforo.release(p_Tokens);
    }

    public boolean getTurnoProductor() {
        return (a_TurnoProductor);
    }
    public void CambioTurno()
    {
        a_TurnoProductor= !a_TurnoProductor;
    }

    public void setPalabra(String p_PalabraActual)
    {
        this.a_PalabraActual = p_PalabraActual;
    }


}   // Buzon
