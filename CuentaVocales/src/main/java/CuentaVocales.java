


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;



/****************************************************************************************************************************************
 *   APLICACIÓN: "CuentaVocales" (con AtomicBoolean)                                                                                    *
 ****************************************************************************************************************************************
 *   PROGRAMACIÓN DE SERVICIOS Y PROCESOS 2DAM  -  Eclipse IDE for Java Developers v2025-09 (4.37.0)                                    *
 ****************************************************************************************************************************************
 *   @author  S.García                                                                                                                  *
 *   @version 1.0a - Versión inicial del algoritmo.                                                                                     *
 *   @since   11NOV2025                                                                                                                 *
 ****************************************************************************************************************************************
 *   COMENTARIOS:                                                                                                                       *
 *        - Cuenta las vocales mayúsculas y minúsculas "básicas" (sin acentos, diéresis, circunflejos, etc).                            *
 *        - Usa una lista de tareas paralelas para cada vocal y un único ejecutor.                                                      *
 *        - Deja los resultados en un objeto Buzon de intercambio.                                                                      *
 *        - Las colisiones a la hora de actualizar los cntadores del Buzon se evitan con un AtomicBoolean.                              *
 *        - La espera forzada de cada proceso hace que la ejecución sea "lenta".                                                        *
 ****************************************************************************************************************************************/
 class CuentaVocales
       {

       // Constantes de clase
       public static final String[] PALABRAS_TEXTO =  
              ("En un lugar de la Mancha de cuyo nombre no quiero acordarme, no ha mucho tiempo que vivía un hidalgo de " +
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
              "merecimiento que merece la vuestra grandeza.").split(" ");
       public static final int NUMERO_HILOS = 5;   // Uno por cada lista de tareas.
       public static final int ESPERA_EJECUTOR = 3;   // Segundos.           
       
       // Atributos de clase.
       volatile Buzon a_Buzon = new Buzon();   // Objeto para intercambio de mensajes y soporte de la parte gráfica.       
 
       // Métodos de clase. 
       public static void main(final String... args)
              {
              CuentaVocales l_Aplicacion = new CuentaVocales(); 
              ThreadPoolExecutor l_Executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(NUMERO_HILOS);
              Analizador l_TareaA = null;
              Analizador l_TareaE = null;
              Analizador l_TareaI = null;
              Analizador l_TareaO = null;
              Analizador l_TareaU = null;
              List<Analizador> l_ListaTareasA = new ArrayList<Analizador>();
              List<Analizador> l_ListaTareasE = new ArrayList<Analizador>();
              List<Analizador> l_ListaTareasI = new ArrayList<Analizador>();
              List<Analizador> l_ListaTareasO = new ArrayList<Analizador>();
              List<Analizador> l_ListaTareasU = new ArrayList<Analizador>();
              int l_Contador = 0;
              long l_TiempoInicial = System.currentTimeMillis();

              System.out.println("> Proceso iniciado.\r");
             
              // Creamos las tareas (objetos de la clase instrumental) y los añadimos a las respectivas listas de tareas.
              for (l_Contador = 0; l_Contador <= PALABRAS_TEXTO.length; l_Contador++)
                  {  
                  l_TareaA = new Analizador(l_Aplicacion.a_Buzon, 'A', l_Contador);  
                  l_TareaE = new Analizador(l_Aplicacion.a_Buzon, 'E', l_Contador);
                  l_TareaI = new Analizador(l_Aplicacion.a_Buzon, 'I', l_Contador);
                  l_TareaO = new Analizador(l_Aplicacion.a_Buzon, 'O', l_Contador);
                  l_TareaU = new Analizador(l_Aplicacion.a_Buzon, 'U', l_Contador);               
                  l_ListaTareasA.add(l_TareaA);  
                  l_ListaTareasE.add(l_TareaE);
                  l_ListaTareasI.add(l_TareaI);
                  l_ListaTareasO.add(l_TareaO);
                  l_ListaTareasU.add(l_TareaU);                  
                  }  

              // Le decimos al gestor de tareas que las tareas de las colecciones ya son elegibles y apagamos el ejecutor.
              try 
                    {
                    l_Executor.invokeAll(l_ListaTareasA);
                    l_Executor.invokeAll(l_ListaTareasE);
                    l_Executor.invokeAll(l_ListaTareasI);
                    l_Executor.invokeAll(l_ListaTareasO);
                    l_Executor.invokeAll(l_ListaTareasU);
                    l_Executor.awaitTermination(ESPERA_EJECUTOR,TimeUnit.SECONDS);
                    l_Executor.shutdown();
                    }
              catch (InterruptedException p_Excepcion)
                    {    
                    System.out.println("ERROR: Ha fallado un invokeAll() del main() con error: " + p_Excepcion);
                    }
              
              // Imprimir resultados y tiempo de ejecución.
              System.out.println("Número de As: " + l_Aplicacion.a_Buzon.getOcurrencias('A'));
              System.out.println("Número de Es: " + l_Aplicacion.a_Buzon.getOcurrencias('E'));
              System.out.println("Número de Is: " + l_Aplicacion.a_Buzon.getOcurrencias('I'));
              System.out.println("Número de Os: " + l_Aplicacion.a_Buzon.getOcurrencias('O'));
              System.out.println("Número de Us: " + l_Aplicacion.a_Buzon.getOcurrencias('U'));
              System.out.println("----------------- ");              
              System.out.println("TOTAL       : " + l_Aplicacion.a_Buzon.getOcurrencias('T'));              
              System.out.println("\r> Tiempo de ejecución: " + (System.currentTimeMillis()-l_TiempoInicial) + "ms\r"); 
                   
              }   // main()
 
       }   // CuentaVocales




 class Analizador implements Callable<Boolean>
       {

       // At6ributos de clase.
       private Buzon a_Buzon = null;   //  Buzón para intercambio de información entre objetos.
       private char a_Vocal = 0;   // La vocal que debe contar el analizador.
       private int a_IndicePalabra = 0;   // El índice de la palabra que debe analizar (no pasamos la palabra en sí para optimizar memoria).
    
       // Constructores de clase.
       public Analizador(Buzon p_Buzon, char p_Vocal, int p_IndicePalabra)
              {
              a_Buzon = p_Buzon;
              a_Vocal = p_Vocal;
              a_IndicePalabra = p_IndicePalabra;
              }
 
        // Métodos de clase.
        @Override
        public Boolean call()
               {

               char l_NuevoCaracter = 0;     
               String l_FraseSuperior = "";
               int l_OcurrenciasVocal = 0;

               l_OcurrenciasVocal = CuentaVocales.PALABRAS_TEXTO[a_IndicePalabra].length() - CuentaVocales.PALABRAS_TEXTO[a_IndicePalabra].toUpperCase().replace(Character.toString(a_Vocal), "").length();
               
               if (l_OcurrenciasVocal > 0)   // Si se ha encontrado en la palabra alguna ocurrencia de la vocal a buscar, la acumulamos.
                  switch (a_Vocal)
                         {
                         case 'A'-> a_Buzon.acumular (a_Vocal, l_OcurrenciasVocal); 
                         case 'E'-> a_Buzon.acumular (a_Vocal, l_OcurrenciasVocal);
                         case 'I'-> a_Buzon.acumular (a_Vocal, l_OcurrenciasVocal);
                         case 'O'-> a_Buzon.acumular (a_Vocal, l_OcurrenciasVocal);
                         case 'U'-> a_Buzon.acumular (a_Vocal, l_OcurrenciasVocal);
                         };
               
               return(false);   // No retornamos nada pues dejamos los resultados en el Buzon.
               
        }   //call()
        
    }   // Analizador
 
 
 
 
 class Buzon 
       {

       // Atributos de clase.
       private int a_AcumuladorA = 0;
       private int a_AcumuladorE = 0;
       private int a_AcumuladorI = 0;
       private int a_AcumuladorO = 0;
       private int a_AcumuladorU = 0;
       private int a_AcumuladorTotal = 0;
       private AtomicBoolean a_Ocupado = new AtomicBoolean(false);

       // Métodos de clase.
       public void acumular(char p_Vocal, int p_OcurrenciasVocal)
              {
           
              /*
                 La actualización de los contadores del Buzon es una "región crítica" dado que dos o más procesos pueden
               intentar actualizar el mismo contador al mismo tiempo, produciendo en en ese caso resultados inconsistentes.
                 Como no hemos visto aún cómo controlar el acceso excluyente a las "regiones críticas", vamos a controlar 
               el riesgo de colisión forzando una espera activa si hay algún otro proceso que esté usando el método acumular()
                 Lo primero que nos viene a la mente es que podríamos usar un boolean para saber si algún proceso 
               ya lo está usando. La idea es básicamente correcta, pero sólo funcionaría en el 90% de los casos pues ese
               boolean sería igualmente una atributo consultado/actualizado en la "región crítica" de acumular().
                 Para asegurarnos al 100% usarewmos en su luagr un AtomicBoolean que garantiza que sólo un proceso puede
               acceder a consultarlo/modificarlo en cada instante de tiempo. Los resultados que deberíamos obtener ahora
               en el 100% de las ejecuciones son As:241, Es:228, Is:79, Os:149, Us: 90, T:787.
               */
              while (!a_Ocupado.compareAndSet(false,true));   // mientras haya otro proceso usando acumular(), esperar.
              
              switch (p_Vocal)
                     {
                     case 'A' -> a_AcumuladorA += p_OcurrenciasVocal; 
                     case 'E' -> a_AcumuladorE += p_OcurrenciasVocal;
                     case 'I' -> a_AcumuladorI += p_OcurrenciasVocal;
                     case 'O' -> a_AcumuladorO += p_OcurrenciasVocal;
                     case 'U' -> a_AcumuladorU += p_OcurrenciasVocal;
                     }
              a_AcumuladorTotal += p_OcurrenciasVocal;
              
              a_Ocupado.set(false);   // Liberar el acceso para que entre el sigiente proceso que esté esperando en el while().
              
              }   // acumular()
       
       public int getOcurrencias(char p_Vocal)
              {
              int l_Acumulador = 0;
              switch (p_Vocal)
                     {
                     case 'A' -> l_Acumulador = a_AcumuladorA; 
                     case 'E' -> l_Acumulador = a_AcumuladorE;
                     case 'I' -> l_Acumulador = a_AcumuladorI;
                     case 'O' -> l_Acumulador = a_AcumuladorO;
                     case 'U' -> l_Acumulador = a_AcumuladorU;
                     case 'T' -> l_Acumulador = a_AcumuladorTotal;                     
                     }
              return(l_Acumulador);
              }   // getOcurrencias()
       
       }   // Buzon
