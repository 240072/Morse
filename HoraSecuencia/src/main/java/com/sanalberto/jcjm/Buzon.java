package com.sanalberto.jcjm;

public class Buzon {
    private String a_Hora = null;
    private int a_secuencia = 0;

    public void setHora(String p_Hora) {
        a_Hora = p_Hora;
    }

    public void setSecuencia(int p_Secuencia) {
        a_secuencia = p_Secuencia;
    }

    public void setImpresor() {

    }

    public String getHora() {
        return (a_Hora);
    }

    public int getSecuencia() {
        return (a_secuencia);
    }
}

