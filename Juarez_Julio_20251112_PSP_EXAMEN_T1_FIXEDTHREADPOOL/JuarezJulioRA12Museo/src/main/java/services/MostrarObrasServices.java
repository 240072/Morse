package services;

import repository.SelectAutorDB;
import repository.SelectCuadroDB;

public class MostrarObrasServices {
    public int buscaridActor(String autor){
        SelectAutorDB selectAutorDB = new SelectAutorDB();
        selectAutorDB.idByAutor(autor);

        int idAutor = 0;
        return idAutor;
    }

    public String buscarTitulo(int idAutor){
        SelectCuadroDB selectCuadroDB = new SelectCuadroDB();
        selectCuadroDB.cuadroByIdAutor(idAutor);

        String titulo = "";
        return titulo;
    }
}
