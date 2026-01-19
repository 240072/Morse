import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;


/****************************************************************************************************************************************
 *   APLICACIÓN: "OcurrenciasPalabras"                                                                                                  *
 ****************************************************************************************************************************************
 *   Este programa procesa un texto palabra a palabra desde varios hilos simultáneos:
 *      1) Seccionador → Envía la siguiente palabra al Buzón.
 *      2) Buscador → Cuenta cuántas veces aparece esa palabra en todo el texto.
 *      3) Impresor → Muestra el resultado por pantalla.
 *
 *   Esta versión se ha modificado para que:
 *      - Cada palabra se cuente e imprima una sola vez.
 *      - No se repitan palabras ya procesadas.
 ****************************************************************************************************************************************/

class OcurrenciasPalabras {

    // TEXTO EN MAYÚSCULAS Y SIN SIGNOS PARA FACILITAR LA COMPARACIÓN
    public static final String TEXTO =
            (" " +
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
                    "merecimiento que merece la vuestra grandeza.")
                    .toUpperCase()
                    .replaceAll("[().,;:]", "");

    // ARRAY CON TODAS LAS PALABRAS DEL TEXTO SEPARADAS
    public static final String[] TEXTO_PALABRAS = TEXTO.split(" ");

    // NÚMERO DE HILOS
    public static final int NUMERO_HILOS = 3;

    // CONFIGURACIÓN DE TIMERS DE LOS HILOS
    public static final int RETRASO_SECCIONADOR = 0;
    public static final int CADENCIA_SECCIONADOR = 100;

    public static final int RETRASO_BUSCADOR = 50;
    public static final int CADENCIA_BUSCADOR = 100;

    public static final int RETRASO_IMPRESOR = 80;
    public static final int CADENCIA_IMPRESOR = 100;

    // BUZÓN COMPARTIDO ENTRE LOS HILOS
    volatile Buzon a_Buzon = new Buzon();


    public static void main(final String... args) {

        long l_TiempoInicial = System.currentTimeMillis();
        OcurrenciasPalabras app = new OcurrenciasPalabras();

        // POOL DE HILOS
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(NUMERO_HILOS);

        // CREAR TAREAS
        Runnable seccionador = new Seccionador(app.a_Buzon);
        Runnable buscador = new Buscador(app.a_Buzon);
        Runnable impresor = new Impresor(app.a_Buzon);

        // PROGRAMACIÓN EN PARALELO
        executor.scheduleWithFixedDelay(seccionador, RETRASO_SECCIONADOR, CADENCIA_SECCIONADOR, TimeUnit.MILLISECONDS);
        executor.scheduleWithFixedDelay(buscador, RETRASO_BUSCADOR, CADENCIA_BUSCADOR, TimeUnit.MILLISECONDS);
        executor.scheduleWithFixedDelay(impresor, RETRASO_IMPRESOR, CADENCIA_IMPRESOR, TimeUnit.MILLISECONDS);

        try {
            executor.awaitTermination(TEXTO_PALABRAS.length, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            System.out.println("ERROR EN awaitTermination(): " + e);
        }

        executor.shutdown();

        System.out.println("\n> Palabras procesadas: " + app.a_Buzon.getPalabrasProcesadas().size());
        System.out.println("> Tiempo de ejecución: " + (System.currentTimeMillis() - l_TiempoInicial) + "ms\n");
    }
}



/******************************************************
 * SECCIONADOR
 * Toma palabras una a una del texto y las mete en el
 * buzón, siempre comprobando que no estén repetidas.
 ******************************************************/
class Seccionador implements Runnable {

    private Buzon a_Buzon;
    private int a_IndicePalabra = 0;

    public Seccionador(Buzon p_Buzon) {
        a_Buzon = p_Buzon;
    }

    @Override
    public void run() {

        // Mientras queden palabras...
        while (a_IndicePalabra < OcurrenciasPalabras.TEXTO_PALABRAS.length) {

            String palabra = OcurrenciasPalabras.TEXTO_PALABRAS[a_IndicePalabra++];

            // Si la palabra ya fue procesada → se ignora
            if (a_Buzon.getPalabrasProcesadas().contains(palabra))
                continue;

            // Si es nueva, se guarda en el buzón
            a_Buzon.setPalabraActual(palabra);
            return;
        }

        // Si ya no quedan palabras
        a_Buzon.setPalabraActual(null);
    }
}



/******************************************************
 * BUSCADOR
 * Cuenta cuántas veces aparece la palabra en el texto.
 ******************************************************/
class Buscador implements Runnable {

    private Buzon a_Buzon;

    public Buscador(Buzon p_Buzon) {
        a_Buzon = p_Buzon;
    }

    @Override
    public void run() {

        String palabra = a_Buzon.getPalabraActual();

        // Si no hay nueva palabra → no se hace nada
        if (palabra == null)
            return;

        // Cuenta ocurrencias
        int num = (OcurrenciasPalabras.TEXTO.split(" " + palabra + " ")).length - 1;

        // Guarda resultado
        a_Buzon.setOcurrenciasPalabraActual(num);
        a_Buzon.getPalabrasProcesadas().add(palabra);
    }
}



/******************************************************
 * IMPRESOR
 * Imprime la palabra junto con el número de ocurrencias
 ******************************************************/
class Impresor implements Runnable {

    private Buzon a_Buzon;

    public Impresor(Buzon p_Buzon) {
        a_Buzon = p_Buzon;
    }

    @Override
    public void run() {

        String palabra = a_Buzon.getPalabraActual();

        if (palabra != null)
            System.out.println(palabra + " → " + a_Buzon.getOcurrenciasPalabraActual());
    }
}



/******************************************************
 * BUZÓN (COMPARTE INFORMACIÓN ENTRE HILOS)
 ******************************************************/
class Buzon {

    private String a_PalabraActual = null;
    private int a_OcurrenciasPalabraActual = 0;

    // CONJUNTO DE PALABRAS YA PROCESADAS
    private Set<String> palabrasProcesadas = new HashSet<>();


    public void setPalabraActual(String p_PalabraActual) {
        a_PalabraActual = p_PalabraActual;
    }

    public String getPalabraActual() {
        return a_PalabraActual;
    }

    public void setOcurrenciasPalabraActual(int p_Ocurrencias) {
        a_OcurrenciasPalabraActual = p_Ocurrencias;
    }

    public int getOcurrenciasPalabraActual() {
        return a_OcurrenciasPalabraActual;
    }

    public Set<String> getPalabrasProcesadas() {
        return palabrasProcesadas;
    }
}