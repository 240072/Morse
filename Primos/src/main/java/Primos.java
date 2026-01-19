import java.util.*;
import java.util.concurrent.*;

class ContadorPrimos implements Callable<Integer> {
    private int inicio;
    private int fin;

    public ContadorPrimos(int inicio, int fin) {
        this.inicio = inicio;
        this.fin = fin;
    }

    private boolean esPrimo(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    @Override
    public Integer call() throws Exception {
        System.out.println("Contando primos en rango " + inicio + "–" + fin + "...");
        int contador = 0;
        for (int i = inicio; i <= fin; i++) {
            if (esPrimo(i)) contador++;
        }
        Thread.sleep(500); // Simula carga de trabajo
        return contador;
    }

    public String getRango() {
        return inicio + "–" + fin;
    }
}

public class Primos {
    public static void main(String[] args) {
        System.out.println("Iniciando conteo de primos...\n");

        ExecutorService executor = Executors.newFixedThreadPool(4);

        List<ContadorPrimos> tareas = List.of(
                new ContadorPrimos(1, 10000),
                new ContadorPrimos(10001, 20000),
                new ContadorPrimos(20001, 30000),
                new ContadorPrimos(30001, 40000)
        );

        try {
            List<Future<Integer>> resultados = executor.invokeAll(tareas);

            int total = 0;
            for (int i = 0; i < tareas.size(); i++) {
                int primos = resultados.get(i).get();
                System.out.printf("Rango %s -> %d primos%n", tareas.get(i).getRango(), primos);
                total += primos;
            }

            System.out.println("\nTotal de primos encontrados: " + total);
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }

        System.out.println("\nConteo completado.");
    }
}