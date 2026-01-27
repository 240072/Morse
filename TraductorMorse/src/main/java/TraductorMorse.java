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

import java.util.concurrent.*;

public class TraductorMorse {
    public static final String TEXTO =
            (" " +  "En un lugar de La Mancha en 1605"// Para que cuente bien las ocurrencias de la primera palabra, el TEXTO debe comenzar por un espacio en blanco.
                    /*"En un lugar de la Mancha de cuyo nombre no quiero acordarme, no ha mucho tiempo que vivía un hidalgo de " +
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
                    "merecimiento que merece la vuestra grandeza."*/).toUpperCase()   // Para evitar que distinga entre mayúsculas y minúsculas.
                    .replaceAll("[().,;:]", "");   // Para evitar que no detecte las palabras acompañadas de estos carácteres.

    public static final String[] TEXTO_PALABRAS = TEXTO.split(" ");
    public static final int NUMERO_HILOS = 2;
    public static final String TEXTO_ORIGINAL="".toUpperCase().trim().replaceAll(" +", " ");
    public static final String ABECEDARIO_MORSE[] = {
            ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..",      // A-I         (00-08)
            ".---", "-.-", ".-..", "--", "-.", "--.--", "---", ".--.", "--.-",  // J-Ñ-Q       (09-17)
            ".-.", "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--..",    // R-Z         (18-26)
            "-----", ".----", "..---", "...--", "....-",                        // 0-4         (27-31)
            ".....", "-....", "--...", "---..", "----.",                        // 5-9         (32-36)
            ".-.-.-", "--..--", "---...", "..--..", "..--..", ".----.",         // . , : ¿ ? ' (37-42)
            "-....-", "-..-.", "-.--.-", "-.--.-", ".-..-." };                  // - / ( ) "   (45-47)

    public static final String ABECEDARIO = "ABCDEFGHIJKLMNÑOPQRSTUVWXYZ" +
            "0123456789" +
            ".,:¿?'-/()\"";

    // Atributos de clase.
    volatile Buzon a_Buzon = new Buzon();   // Objeto para intercambio de mensajes.

    static void main() {

        TraductorMorse l_Aplicacion = new TraductorMorse();
        ThreadPoolExecutor l_Executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(NUMERO_HILOS);
        Productor l_Tarea1 = new Productor(l_Aplicacion.a_Buzon);    // Semáforo de la calle 1.
        Traductor l_Tarea2 = new Traductor(l_Aplicacion.a_Buzon);    // Semáforo de la calle 2.

        l_Executor.execute(l_Tarea1);
        l_Executor.execute(l_Tarea2);

        l_Executor.shutdown();

    }   // main()

}   // TraductorMorse

class Productor implements Runnable
{
    private Buzon a_Buzon = null;
    private String[] a_PalabrasTraducir = null;

    public  Productor(Buzon p_Buzon)
    {
        a_Buzon = p_Buzon;
        a_PalabrasTraducir = TraductorMorse.TEXTO_PALABRAS;
    }   //Productor()

    @Override
    public void run()
    {
        int l_Indice = 0;
        while(l_Indice<=a_PalabrasTraducir.length){

            a_Buzon.adquirir(1);
            if (a_Buzon.getTurnoProductor())
            {
                if(l_Indice==a_PalabrasTraducir.length){
                    a_Buzon.setPalabra(null);
                }else{
                a_Buzon.setPalabra(a_PalabrasTraducir[l_Indice]);}
                l_Indice++;
                a_Buzon.CambioTurno();
            }
        a_Buzon.liberar(1);
        }

        System.out.println("Productor");
    }   //run()

}   // Productor

class Traductor implements Runnable
{
    MorseAudio l_Reproductor = new MorseAudio();
    private Buzon a_Buzon = null;

    public Traductor (Buzon p_Buzon)
    {
        a_Buzon = p_Buzon;
    }
    // Traductor()

    @Override
    public void run()
    {
        String l_Palabra = "";
        String l_PalabraTraducida = null;
        while(l_Palabra!=null)
        {
            a_Buzon.adquirir(1);

            if (!a_Buzon.getTurnoProductor())
            {
                l_Palabra=a_Buzon.getPalabraActual();
                if (l_Palabra!=null){
                l_PalabraTraducida = traduccionMorse(l_Palabra);
                System.out.println(l_Palabra + " -> " + l_PalabraTraducida);
                l_Reproductor.reproducirAudioMorse(l_PalabraTraducida);
                l_Reproductor.silencio("PALABRA");
                }
                a_Buzon.CambioTurno();
            }
            a_Buzon.liberar(1);
        }
        System.out.println("Traductor");
    }    // run()

    public String traduccionMorse(String p_PalabraTraducir)
    {
        int l_IndiceLetra = 0;
        int l_IndiceAbecedario = 0;
        char l_Letra = 0;
        String l_PalabraTraducida="";
        int l_Indice =0;

        while (l_Indice<p_PalabraTraducir.length())
        {
            l_Letra= p_PalabraTraducir.charAt(l_Indice++);
            if (TraductorMorse.ABECEDARIO.indexOf(l_Letra)!=-1){
                l_PalabraTraducida += TraductorMorse.ABECEDARIO_MORSE[TraductorMorse.ABECEDARIO.indexOf(l_Letra)] + " ";// Dejamos un espacio en blanco para que al traducir nos queden las letras separadas
            }else{
                System.out.println("ERROR: El carácter " + l_Letra + " no se puede traducir");
            }
        }
        return(l_PalabraTraducida);
    }

}   // Traductor

class Buzon
{
    private String a_PalabraActual;
    private Semaphore a_Semaforo = new Semaphore(1);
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

    public String getPalabraActual()
    {
       return this.a_PalabraActual;
    }

}   // Buzon