import java.util.*;
import java.util.concurrent.*;

public class TareasProgramadas2 {
    public static final int NUMERO_HILOS = 5;
    public static final List<Character> VOCAL_A = Arrays.asList('a', 'e', 'i', 'o', 'u');

    public static void main(String[] args) throws Exception {
        String texto = Buzon.TEXTO.toLowerCase();

        ThreadPoolExecutor executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(NUMERO_HILOS);
        Map<Character, Future<Integer>> resultados = new HashMap<>();

        // Lanzar una tarea por cada vocal
        for (char vocal : VOCAL_A) {
            Contar tarea = new Contar(texto, vocal);
            Future<Integer> futuro = executor.submit(tarea);
            resultados.put(vocal, futuro);
        }

        executor.shutdown();

        // Mostrar el número total de apariciones por vocal
        System.out.println("*** Cantidad de apariciones de cada vocal ***");
        for (char vocal : VOCAL_A) {
            System.out.println(vocal + ": " + resultados.get(vocal).get());
        }

        // Calcular qué palabra tiene más de cada vocal
        System.out.println("\n*** Palabra con más repeticiones de cada vocal ***");
        String[] l_Palabras = texto.split("\\W+"); // separa por cualquier carácter no alfanumérico
        for (char l_Vocal : VOCAL_A) {
            String l_PalabraMax = "";
            int l_Max = 0;
            for (String p_Palabra : l_Palabras) {
                int l_Cuenta = contarVocal(p_Palabra, l_Vocal);
                if (l_Cuenta > l_Max) {
                    l_Max = l_Cuenta;
                    l_PalabraMax = p_Palabra;
                }
            }
            System.out.println("Vocal '" + l_Vocal + "': '" + l_PalabraMax + "' (" + l_Max + " veces)");
        }
    }

    // Método auxiliar para contar vocales dentro de una palabra
    public static int contarVocal(String p_Palabra, char p_Vocal) {
        int contador = 0;
        for (char c : p_Palabra.toCharArray()) {
            if (c == p_Vocal) contador++;
        }
        return contador;
    }
}

class Contar implements Callable<Integer> {
    private final String TEXTO;
    private final char VOCAL;

    public Contar(String p_Texto, char p_Vocal) {
        this.TEXTO = p_Texto;
        this.VOCAL = p_Vocal;
    }

    @Override
    public Integer call() {
        int contador = 0;
        for (char c : TEXTO.toCharArray()) {
            if (c == VOCAL) contador++;
        }
        return contador;
    }
}

class Buzon {
    public static final String TEXTO =
            "En un lugar de la Mancha, de cuyo nombre no quiero acordarme, " +
                    "no ha mucho tiempo que vivía un hidalgo de los de lanza en astillero, " +
                    "adarga antigua, rocín flaco y galgo corredor. Una olla de algo más vaca que carnero, " +
                    "salpicón las más noches, duelos y quebrantos los sábados, lentejas los viernes, " +
                    "algún palomino de añadidura los domingos, consumían las tres partes de su hacienda. " +
                    "El resto della concluían sayo de velarte, calzas de velludo para las fiestas con sus pantuflos de lo mismo, " +
                    "los días de entre semana se honraba con su vellori de lo más fino. Tenía en su casa una ama que pasaba de los cuarenta, " +
                    "y una sobrina que no llegaba a los veinte, y un mozo de campo y plaza, que así ensillaba el rocín como tomaba la podadera. " +
                    "Frisaba la edad de nuestro hidalgo con los cincuenta años, era de complexión recia, seco de carnes, enjuto de rostro;" +
                    " gran madrugador y amigo de la caza. Quieren decir que tenía el sobrenombre de Quijada o Quesada " +
                    "(que en esto hay alguna diferencia en los autores que deste caso escriben)," +
                    " aunque por conjeturas verosímiles se deja entender que se llama Quijana; " +
                    "pero esto importa poco a nuestro cuento; basta que en la narración dél no se salga un punto de la verdad." +
                    " Es, pues, de saber, que este sobredicho hidalgo, los ratos que estaba ocioso (que eran los más del año)" +
                    " se daba a leer libros de caballerías con tanta afición y gusto, que olvidó casi de todo punto el ejercicio de la caza," +
                    " y aun la administración de su hacienda; y llegó a tanto su curiosidad y desatino en esto, que vendió muchas hanegas de tierra de sembradura," +
                    " para comprar libros de caballerías en que leer; y así llevó a su casa todos cuantos pudo haber dellos;" +
                    " y de todos ningunos le parecían tan bien como los que compuso el famoso Feliciano de Silva: porque la claridad de su prosa," +
                    " y aquellas intrincadas razones suyas, le parecían de perlas; y más cuando llegaba a leer aquellos requiebros y cartas de desafío," +
                    " donde en muchas partes hallaba escrito: la razón de la sinrazón que a mi razón se hace, de tal manera mi razón enflaquece," +
                    " que con razón me quejo de la vuestra fermosura, y también cuando leía:" +
                    " los altos cielos que de vuestra divinidad divinamente con las estrellas se fortifican," +
                    " y os hacen merecedora del merecimiento que merece la vuestra grandeza.";
}