package com.sanalberto.jcjm;

import java.util.concurrent.Callable;

public class Multiplos5 {
    public static final int NUMERO_HILOS= 3;
    public static final int NUMERO_MULTIPLICACIONES = 100;
    public static final int OPERANDO1 = 5;

    private class Multiplos5 implements Callable<Integer>
    {

        private int a_Operando2;

        public Multiplos5(int p_Operando2) {
            this.a_Operando2 = p_Operando2;
        }
        @Override
        public Integer call() throws Exception {
            return OPERANDO1 * this.a_Operando2;
        }
    }
}
