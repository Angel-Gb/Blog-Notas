package com.example.blogdenotas.dao;

import com.example.blogdenotas.negocio.Nota;

import java.util.List;

public interface NotaDAO {
    List<Nota> cargarNotas();
    void guardarNotas(List<Nota> notas);
}
