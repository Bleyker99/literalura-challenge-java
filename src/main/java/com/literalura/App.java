package com.literalura;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CatalogoLibros catalogo = new CatalogoLibros();
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n=== LiterAlura ===");
            System.out.println("1. Buscar libro por título");
            System.out.println("2. Listar todos los libros guardados");
            System.out.println("3. Listar autores");
            System.out.println("4. Buscar libros por idioma");
            System.out.println("5. Buscar autor por nombre");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1 -> {
                    System.out.print("Ingrese el título del libro: ");
                    String titulo = scanner.nextLine();
                    catalogo.buscarLibroPorTitulo(titulo);
                }
                case 2 -> catalogo.listarLibros();
                case 3 -> catalogo.listarAutores();
                case 4 -> {
                    System.out.print("Ingrese el idioma (es, en, fr, pt): ");
                    String idioma = scanner.nextLine();
                    catalogo.buscarLibrosPorIdioma(idioma);
                }
                case 5 -> {
                    System.out.print("Ingrese el nombre del autor: ");
                    String autor = scanner.nextLine();
                    catalogo.buscarAutor(autor);
                }
                case 0 -> System.out.println("Saliendo del programa...");
                default -> System.out.println("Opción inválida. Intenta de nuevo.");
            }
        }
    }
}
