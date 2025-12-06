package com.example.blogdenotas.dao;

import com.example.blogdenotas.negocio.Nota;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.Base64;

public class ArchivoNotaDAO implements NotaDAO {
    private final Path RUTA = Paths.get("notas.txt");

    @Override
    public List<Nota> cargarNotas() {
        List<Nota> lista = new ArrayList<>();
        if (!Files.exists(RUTA)) {
            return lista; // no existe archivo -> lista vacía
        }
        try {
            List<String> lineas = Files.readAllLines(RUTA, StandardCharsets.UTF_8);
            for (String linea : lineas) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split("\\|", 4);
                if (partes.length < 4) continue; // línea corrupta -> saltar
                int id = Integer.parseInt(partes[0]);
                String titulo = partes[1];
                String base64Contenido = partes[2];
                String fechaStr = partes[3];
                String contenido = "";
                try {
                    byte[] decoded = Base64.getDecoder().decode(base64Contenido);
                    contenido = new String(decoded, StandardCharsets.UTF_8);
                } catch (IllegalArgumentException e) {
                    contenido = ""; // si hay error en base64, dejar vacío
                }
                LocalDate fecha = LocalDate.parse(fechaStr);
                lista.add(new Nota(id, titulo, contenido, fecha));
            }
        } catch (IOException ex) {
            ex.printStackTrace();
            // en caso de error devolvemos lo que hay (posible lista vacía)
        }
        return lista;
    }

    @Override
    public void guardarNotas(List<Nota> notas) {
        // crear directorio si hace falta
        try (BufferedWriter bw = Files.newBufferedWriter(RUTA, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Nota n : notas) {
                String base64Contenido = Base64.getEncoder()
                        .encodeToString(n.getContenido().getBytes(StandardCharsets.UTF_8));
                String linea = String.format("%d|%s|%s|%s", n.getId(), escapePipe(n.getTitulo()), base64Contenido, n.getFecha().toString());
                bw.write(linea);
                bw.newLine();
            }
            bw.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private String escapePipe(String s) {
        if (s == null) return "";
        return s.replace("|", "¦");
    }
}
