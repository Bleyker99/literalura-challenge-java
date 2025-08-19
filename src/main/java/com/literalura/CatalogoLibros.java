package com.literalura;

import com.google.gson.*;
import java.io.*;
import java.net.*;
import java.sql.*;
import java.util.*;

public class CatalogoLibros {
    private final String URL_API = "https://gutendex.com/books/?search=";
    private Connection conn;

    public CatalogoLibros() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:literatura.db");
            Statement stmt = conn.createStatement();
            stmt.execute("CREATE TABLE IF NOT EXISTS libros (id INTEGER PRIMARY KEY AUTOINCREMENT, titulo TEXT, autor TEXT, idioma TEXT)");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void buscarLibroPorTitulo(String titulo) {
        try {
            String json = new String(new URL(URL_API + URLEncoder.encode(titulo, "UTF-8")).openStream().readAllBytes());
            JsonObject jsonObject = JsonParser.parseString(json).getAsJsonObject();
            JsonArray resultados = jsonObject.getAsJsonArray("results");

            if (resultados.size() > 0) {
                JsonObject libro = resultados.get(0).getAsJsonObject();
                String tituloLibro = libro.get("title").getAsString();
                String idioma = libro.getAsJsonArray("languages").get(0).getAsString();
                String autor = libro.getAsJsonArray("authors").size() > 0 ? libro.getAsJsonArray("authors").get(0).getAsJsonObject().get("name").getAsString() : "Desconocido";

                guardarLibro(tituloLibro, autor, idioma);
                System.out.println("Libro encontrado y guardado: " + tituloLibro + " de " + autor);
            } else {
                System.out.println("No se encontraron libros con ese título.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void guardarLibro(String titulo, String autor, String idioma) {
        try {
            PreparedStatement pstmt = conn.prepareStatement("INSERT INTO libros (titulo, autor, idioma) VALUES (?, ?, ?)");
            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.setString(3, idioma);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void listarLibros() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM libros");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("titulo") + " (" + rs.getString("autor") + ") - " + rs.getString("idioma"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void listarAutores() {
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT DISTINCT autor FROM libros");
            while (rs.next()) {
                System.out.println("Autor: " + rs.getString("autor"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void buscarLibrosPorIdioma(String idioma) {
        try {
            PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM libros WHERE idioma = ?");
            pstmt.setString(1, idioma);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getString("titulo") + " - " + rs.getString("autor"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void buscarAutor(String nombre) {
        try {
            PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM libros WHERE autor LIKE ?");
            pstmt.setString(1, "%" + nombre + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getString("titulo") + " - " + rs.getString("autor"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
