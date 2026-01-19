import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class VendingDisplay {

    private static final int NUM_HILOS = 3;

    private static final int DELAY_SCROLL_MS = 500;      // 0.5 segundos
    private static final int DELAY_FECHA_MS = 1000;      // 1 segundo
    private static final int DELAY_IMPRESOR_MS = 250;    // 0.25 segundos
    private static final int DURACION_MS = 15000;        // 15 segundos de simulación

    // Buzón compartido
    volatile Buzon buzon = new Buzon();

    public static void main(String[] args) throws InterruptedException {
        VendingDisplay app = new VendingDisplay();

        // Creamos el planificador con 3 hilos (una tarea por hilo)
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(NUM_HILOS);

        // Tareas
        Runnable tareaLineaSuperior = new LineaSuperior(app.buzon);
        Runnable tareaLineaInferior = new LineaInferior(app.buzon);
        Runnable tareaImpresor = new Impresor(app.buzon);

        // Programación de tareas con cadencias diferentes
        scheduler.scheduleWithFixedDelay(tareaLineaSuperior, 0, DELAY_SCROLL_MS, TimeUnit.MILLISECONDS);
        scheduler.scheduleWithFixedDelay(tareaLineaInferior, 0, DELAY_FECHA_MS, TimeUnit.MILLISECONDS);
        scheduler.scheduleWithFixedDelay(tareaImpresor, 0, DELAY_IMPRESOR_MS, TimeUnit.MILLISECONDS);

        // Esperar un tiempo de simulación y luego finalizar
        Thread.sleep(DURACION_MS);
        scheduler.shutdownNow();
        System.out.println("\n--- Simulación finalizada ---");
    }
}

/********************************************************************************************************************
 *   CLASE: Buzon  (memoria intermedia compartida entre las tareas)                                                 *
 ********************************************************************************************************************/
class Buzon {
    private String lineaSuperior = "";
    private String lineaInferior = "";

    public synchronized void setLineaSuperior(String texto) { lineaSuperior = texto; }
    public synchronized void setLineaInferior(String texto) { lineaInferior = texto; }

    public synchronized String getLineaSuperior() { return lineaSuperior; }
    public synchronized String getLineaInferior() { return lineaInferior; }
}

/********************************************************************************************************************
 *   CLASE: LineaSuperior (scroll de mensajes)                                                                      *
 ********************************************************************************************************************/
class LineaSuperior implements Runnable {
    private Buzon buzon;
    private String[] mensajes = {
            "Bienvenido a la máquina de vending  ",
            "Seleccione su producto favorito  ",
            "Gracias por su compra  "
    };

    private int indiceMensaje = 0;
    private String textoActual;
    private int posicion = 0;
    private static final int LONGITUD_VENTANA = 25;

    public LineaSuperior(Buzon b) {
        this.buzon = b;
        this.textoActual = mensajes[0];
    }

    @Override
    public void run() {
        // Generar scroll horizontal
        if (textoActual.length() < LONGITUD_VENTANA)
            textoActual += " ".repeat(LONGITUD_VENTANA);

        String desplazado = textoActual.substring(posicion)
                + textoActual.substring(0, posicion);

        buzon.setLineaSuperior(desplazado.substring(0, Math.min(LONGITUD_VENTANA, desplazado.length())));

        posicion++;
        if (posicion >= textoActual.length()) {
            posicion = 0;
            indiceMensaje = (indiceMensaje + 1) % mensajes.length;
            textoActual = mensajes[indiceMensaje];
        }
    }
}

/********************************************************************************************************************
 *   CLASE: LineaInferior (fecha y hora actual)                                                                    *
 ********************************************************************************************************************/
class LineaInferior implements Runnable {
    private Buzon buzon;

    public LineaInferior(Buzon b) { this.buzon = b; }

    @Override
    public void run() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        buzon.setLineaInferior(formato.format(LocalDateTime.now()));
    }
}

/********************************************************************************************************************
 *   CLASE: Impresor (pinta ambas líneas en pantalla)                                                              *
 ********************************************************************************************************************/
class Impresor implements Runnable {
    private Buzon buzon;

    public Impresor(Buzon b) { this.buzon = b; }

    @Override
    public void run() {
        // Simula la pantalla refrescándose cada 0.25s
        System.out.print("\033[H\033[2J"); // limpia consola (si el terminal lo soporta)
        System.out.flush();
        System.out.println("----------------------------------------");
        System.out.println(buzon.getLineaSuperior());
        System.out.println(buzon.getLineaInferior());
        System.out.println("----------------------------------------");
    }
}
