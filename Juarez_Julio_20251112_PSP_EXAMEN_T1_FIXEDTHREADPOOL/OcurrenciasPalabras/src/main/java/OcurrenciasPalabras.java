/****************************************************************************************************************************************
 *   APLICACIÓN: "OcurrenciasPalabras"
 ****************************************************************************************************************************************
 *   PROGRAMACIÓN DE SERVICIOS Y PROCESOS 2DAM  
 ****************************************************************************************************************************************
 *   Este programa analiza un texto palabra por palabra, usando 3 tareas ejecutadas en paralelo:
 *
 *   1) Seccionador → Va leyendo palabra a palabra del texto original y las mete en un buzón compartido.
 *   2) Buscador     → Cada vez que hay una palabra nueva en el buzón, cuenta cuántas veces aparece en el texto completo.
 *   3) Impresor     → Imprime la palabra y el número de ocurrencias calculadas.
 *
 *   Las tres tareas se ejecutan periódicamente usando ScheduledExecutorService.
 *
 *   El buzón (clase Buzon) sirve como memoria compartida para comunicar las tareas.
 ****************************************************************************************************************************************/

import java.util.concurrent.*;

class OcurrenciasPalabras2 {

    // TEXTO ORIGINAL que será analizado
    // ◼ Se pasa a mayúsculas para evitar diferencias entre mayúsculas y minúsculas.
    // ◼ Se eliminan caracteres como comas, puntos... para que no interfieran en el conteo.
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
                    .replaceAll("[().,;:]", "");    // ◼ Eliminamos puntuación

    // Convertimos el texto en un array de palabras para procesarlas una a una
    public static final String[] TEXTO_PALABRAS = TEXTO.split(" ");

    // Cantidad de hilos en paralelo (una tarea por hilo)
    public static final int NUMERO_HILOS = 3;

    // Tiempos de planificación de cada tarea
    public static final int RETRASO_SECCIONADOR  = 0;
    public static final int CADENCIA_SECCIONADOR = 1000;

    public static final int RETRASO_BUSCADOR  = 250;
    public static final int CADENCIA_BUSCADOR = 1000;

    public static final int RETRASO_IMPRESOR  = 500;
    public static final int CADENCIA_IMPRESOR = 1000;

    // Objeto compartido tipo “buzón"
    volatile Buzon a_Buzon = new Buzon();

    public static void main(String[] args) {

        long tiempoInicial = System.currentTimeMillis();

        // Instancia de la aplicación
        OcurrenciasPalabras app = new OcurrenciasPalabras();

        // Crea un pool con 3 hilos (uno para cada tarea)
        ScheduledExecutorService ejecutorPlan =
                Executors.newScheduledThreadPool(NUMERO_HILOS);

        // Creamos las 3 tareas que se ejecutarán en paralelo eternamente
        Runnable seccionador = new Seccionador(app.a_Buzon);
        Runnable buscador    = new Buscador(app.a_Buzon);
        Runnable impresor    = new Impresor(app.a_Buzon);

        // Programamos cada una con su cadencia
        ejecutorPlan.scheduleWithFixedDelay(seccionador, RETRASO_SECCIONADOR,
                CADENCIA_SECCIONADOR, TimeUnit.MILLISECONDS);

        ejecutorPlan.scheduleWithFixedDelay(buscador, RETRASO_BUSCADOR,
                CADENCIA_BUSCADOR, TimeUnit.MILLISECONDS);

        ejecutorPlan.scheduleWithFixedDelay(impresor, RETRASO_IMPRESOR,
                CADENCIA_IMPRESOR, TimeUnit.MILLISECONDS);

        // Esperamos tantos segundos como número de palabras (tiempo suficiente para procesar todas)
        try {
            ejecutorPlan.awaitTermination(TEXTO_PALABRAS.length, TimeUnit.SECONDS);
        }
        catch (InterruptedException e) {
            System.out.println("ERROR durante awaitTermination(): " + e);
        }

        // Cerramos finalmente el pool
        ejecutorPlan.shutdown();

        System.out.println("\n> Palabras procesadas: " + TEXTO_PALABRAS.length);
        System.out.println("> Tiempo total: " + (System.currentTimeMillis() - tiempoInicial) + " ms");
    }
}


/****************************************************************************************************************************************
 *   TAREA 1 → SECCIONADOR
 *
 *   Esta tarea va leyendo palabra a palabra del texto original y la mete en el buzón compartido.
 *   Cada vez que cambia el valor del buzón, otra tarea podrá empezar a usarlo.
 ****************************************************************************************************************************************/
class Seccionador implements Runnable {

    private Buzon buzón;
    private int indice = 0;      // Índice de la palabra actual

    public Seccionador(Buzon b) { this.buzón = b; }

    @Override
    public void run() {

        // Si aún quedan palabras...
        if (indice < OcurrenciasPalabras.TEXTO_PALABRAS.length) {

            // Guardamos la palabra en el buzón
            buzón.setPalabraActual(OcurrenciasPalabras.TEXTO_PALABRAS[indice]);

            indice++;

        } else {
            // No quedan más palabras
            buzón.setPalabraActual(null);
        }
    }
}


/****************************************************************************************************************************************
 *   TAREA 2 → BUSCADOR
 *
 *   Se ejecuta periódicamente y:
 *      1) Lee la palabra que está en el buzón.
 *      2) Recorre el texto entero contando cuántas veces aparece.
 *      3) Guarda el número resultante en el buzón para que otra tarea lo imprima.
 ****************************************************************************************************************************************/
class Buscador implements Runnable {

    private Buzon buzón;

    public Buscador(Buzon b) { this.buzón = b; }

    @Override
    public void run() {

        String palabra = buzón.getPalabraActual();

        // Si ya no hay palabras, no hacemos nada más
        if (palabra == null)
            return;

        int contador = 0;

        // Recorremos TODO el texto contando coincidencias
        for (String p : OcurrenciasPalabras.TEXTO_PALABRAS) {
            if (p.equals(palabra)) {
                contador++;
            }
        }

        // Guardamos en el buzón el número de ocurrencias de esta palabra
        buzón.setOcurrenciasPalabraActual(contador);
    }
}


/****************************************************************************************************************************************
 *   TAREA 3 → IMPRESOR
 *
 *   Cada vez que se ejecuta:
 *       - Lee el contenido del buzón
 *       - Imprime la palabra y el número de veces que aparece
 ****************************************************************************************************************************************/
class Impresor implements Runnable {

    private Buzon buzón;

    public Impresor(Buzon b) { this.buzón = b; }

    @Override
    public void run() {

        String palabra = buzón.getPalabraActual();

        // Si ya no quedan palabras, salimos
        if (palabra == null)
            return;

        System.out.println(palabra + " : " + buzón.getOcurrenciasPalabraActual());
    }
}


/****************************************************************************************************************************************
 *   CLASE BUZON (MEMORIA COMPARTIDA)
 *
 *   Actúa como “zona de intercambio” entre las tareas.
 *   Aquí se deja:
 *        - La palabra actual a analizar
 *        - El número de veces que aparece en el texto
 *
 *   Las tareas NO se llaman directamente entre sí: sólo comparten este buzón.
 ****************************************************************************************************************************************/
class Buzon {

    private String palabraActual;          // Última palabra procesada
    private int ocurrenciasPalabraActual; // Número de veces que aparece

    public void setPalabraActual(String palabra) {
        this.palabraActual = palabra;
    }

    public String getPalabraActual() {
        return palabraActual;
    }

    public void setOcurrenciasPalabraActual(int occ) {
        this.ocurrenciasPalabraActual = occ;
    }

    public int getOcurrenciasPalabraActual() {
        return ocurrenciasPalabraActual;
    }
}