import java.util.*;
import java.util.concurrent.*;


class CalculoNota implements Callable<Double> {
    private String nombre;
    private List<Double> notas;

    public CalculoNota(String nombre, List<Double> notas) {
        this.nombre = nombre;
        this.notas = notas;
    }

    @Override
    public Double call() throws Exception {
        System.out.println("Calculando nota de " + nombre + "...");
        Thread.sleep(1000); // Simula trabajo
        double suma = 0;
        for (double n : notas) suma += n;
        return suma / notas.size();
    }

    public String getNombre() {
        return nombre;
    }
}

public class Notas {
    public static void main(String[] args) {
        System.out.println("Iniciando cálculo de notas...\n");

        ExecutorService executor = Executors.newFixedThreadPool(3);

        List<CalculoNota> tareas = List.of(
                new CalculoNota("Ana", List.of(8.0, 7.5, 8.0)),
                new CalculoNota("Luis", List.of(5.5, 6.0, 7.8)),
                new CalculoNota("Marta", List.of(9.0, 8.5, 9.2)),
                new CalculoNota("Jorge", List.of(4.0, 5.5, 6.5)),
                new CalculoNota("Lucía", List.of(9.5, 8.7, 9.0))
        );

        try {
            List<Future<Double>> resultados = executor.invokeAll(tareas);

            for (int i = 0; i < tareas.size(); i++) {
                String nombre = tareas.get(i).getNombre();
                double nota = resultados.get(i).get();
                System.out.printf("Resultado: %s -> %.2f%n", nombre, nota);
            }

        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }

        System.out.println("\nCálculo completado.");
    }
}