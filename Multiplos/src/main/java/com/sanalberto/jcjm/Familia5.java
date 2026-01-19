package com.sanalberto.jcjm;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Familia5 {
    public static final int NUMERO_HILOS = 3;
    public static final int TOPE_MAXIMO = 3;
    public static final int FAMILIA = 5;

    private class VerificaMultiplo implements Callable<Boolean> { // Pedimos que sea Boolean para que sólo verifique si es o no lo es
        private int a_Numero;

        public VerificaMultiplo(int p_Numero) {
            this.a_Numero = p_Numero;
        }

        @Override
        public Boolean call() {
            return (a_Numero % FAMILIA == 0); // Si el resto es 0 entendemos que si es divisible entre el multiplicador
        }
    }

    private class VerificaSumaDigitos implements Callable<Boolean> {
        private int l_Numero;

        public VerificaSumaDigitos(int p_Numero) {
            this.l_Numero = p_Numero;
        }

        @Override
        public Boolean call() {
            int l_Suma = 0;
            int l_Resultado = l_Numero;
            while (l_Resultado != 0) {
                l_Suma += l_Resultado % 10;
                l_Resultado /= 10;
            }
            return (l_Suma % FAMILIA == 0);
        }
    }

    public static <Multiplos> void main(String[] args) {
        Familia5 familia = new Familia5();
        ThreadPoolExecutor executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(NUMERO_HILOS);

        List<VerificaMultiplo> tareasMultiplo = new ArrayList<>();
        List<VerificaSumaDigitos> tareasSumaDigitos = new ArrayList<>();
        List<Future<Boolean>> resultadosMultiplo = new ArrayList<>();
        List<Future<Boolean>> resultadosSumaDigitos = new ArrayList<>();

        // Crear tareas para cada número en el rango
        for (int l_Contador = 0; l_Contador < TOPE_MAXIMO; l_Contador++) {
            tareasMultiplo.add(familia.new VerificaMultiplo(l_Contador));
            tareasSumaDigitos.add(familia.new VerificaSumaDigitos(l_Contador));
        }

        try {
            // Ejecutar todas las tareas de verificación de múltiplos
            resultadosMultiplo = executor.invokeAll(tareasMultiplo);
            // Ejecutar todas las tareas de verificación de suma de dígitos
            resultadosSumaDigitos = executor.invokeAll(tareasSumaDigitos);
        } catch (InterruptedException p_excepcion) {
            System.out.println("ERROR: " + p_excepcion.getMessage());
        }

        executor.shutdown();

        // Mostrar números que cumplen ambas condiciones
        System.out.println("Números que cumplen ambas condiciones:");
        for (int l_Contador = 1; l_Contador < TOPE_MAXIMO; l_Contador++) {
            try {
                boolean esMultiplo = resultadosMultiplo.get(l_Contador).get();
                boolean sumaDigitosMultiplo = resultadosSumaDigitos.get(l_Contador).get();
                // Aquí comprobamos que cumpla las dos condiciones
                if (esMultiplo && sumaDigitosMultiplo) {
                    System.out.println("El Número: " + l_Contador +
                            " es múltiplo de " + FAMILIA +
                            " y la suma de sus dígitos es múltiplo de " + FAMILIA);
                }
            } catch (InterruptedException | ExecutionException p_Excepcion) {
                System.out.println("ERROR: " + p_Excepcion.getMessage());
            }
        }
    }
}
