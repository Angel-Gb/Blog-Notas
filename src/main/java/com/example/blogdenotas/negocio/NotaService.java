package com.example.blogdenotas.negocio;

import com.example.blogdenotas.dao.ArchivoNotaDAO;
import com.example.blogdenotas.dao.NotaDAO;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class NotaService {
    private List<Nota> notas;
    private final NotaDAO dao;

    public NotaService() {
        dao = new ArchivoNotaDAO();
        notas = new ArrayList<>(dao.cargarNotas());
    }

    public List<Nota> listarNotas() {
        // devolver copia defensiva para evitar manipulación externa
        return new ArrayList<>(notas);
    }

    public void agregarNota(String titulo, String contenido) {
        int nuevoId = generarNuevoId();
        Nota n = new Nota(nuevoId, titulo, contenido, LocalDate.now());
        notas.add(n);
        persistir();
    }

    public void actualizarNota(int id, String titulo, String contenido) {
        for (Nota n : notas) {
            if (n.getId() == id) {
                n.setTitulo(titulo);
                n.setContenido(contenido);
                // no cambiamos fecha
                persistir();
                return;
            }
        }
    }

    public void eliminarNota(int id) {
        notas.removeIf(n -> n.getId() == id);
        persistir();
    }

    public List<Nota> buscarNotas(String clave) {
        if (clave == null || clave.trim().isEmpty()) return listarNotas();
        String q = clave.toLowerCase();
        return notas.stream()
                .filter(n -> (n.getTitulo() != null && n.getTitulo().toLowerCase().contains(q)) ||
                        (n.getContenido() != null && n.getContenido().toLowerCase().contains(q)))
                .collect(Collectors.toList());
    }

    private int generarNuevoId() {
        return notas.stream().mapToInt(Nota::getId).max().orElse(0) + 1;
    }

    private void persistir() {
        dao.guardarNotas(notas);
    }
}
