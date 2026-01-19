package com.sanalberto.jcjm;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

import static com.sanalberto.jcjm.Multiplos5.NUMERO_HILOS;
import static com.sanalberto.jcjm.Multiplos5.NUMERO_MULTIPLICACIONES;
import static com.sanalberto.jcjm.Multiplos5.OPERANDO1;

public class Main {
    public static void main(String[] args) {
        Multiplos5 l_Aplicacion = new Multiplos5();
        ThreadPoolExecutor l_Executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(NUMERO_HILOS);
        Multiplos5 l_Tarea = null;
        List<Integer> l_ListaMultiplos = new ArrayList<Multiplos5>();
        List<Future<Integer>> l_ListaResultados = null;
        Future<Integer> l_Resultado = null;

        int l_EsMultiplo;


    }

    private static void buscarMultiplos(List<Integer> l_ListaMultiplos) {
        int l_Contador = 0;
            for (l_Contador = 0; l_Contador < NUMERO_MULTIPLICACIONES; l_Contador++) {
                if (l_Contador % OPERANDO1 == 0) {
                    l_ListaMultiplos.add(l_Contador);
                }
            }
        }
    }

