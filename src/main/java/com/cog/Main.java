package com.cog;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

public class Main {

    public static void main(String[] args) {

        System.out.println("==================================");
        System.out.println(" LABORATORIO WEB SCRAPING");
        System.out.println("==================================\n");

        try {

            // Dirección del sitio web
            String url = "https://books.toscrape.com/";

            // Conexión con la página
            Document pagina = Jsoup.connect(url).get();

            // Obtener título de la página
            String titulo = pagina.title();

            System.out.println("Página Analizada: " + titulo);
            System.out.println("\nLISTA DE LIBROS:\n");

            // Obtener nombres de libros
            Elements libros = pagina.select("h3 a");

            // Obtener precios
            Elements precios = pagina.select(".price_color");

            // Obtener disponibilidad
            Elements disponibilidad = pagina.select(".availability");

            // Mostrar información
            for (int i = 0; i < 10; i++) {

                String nombre = libros.get(i).attr("title");
                String precio = precios.get(i).text();
                String estado = disponibilidad.get(i).text().trim();

                System.out.println("Libro #" + (i + 1));
                System.out.println("Nombre: " + nombre);
                System.out.println("Precio: " + precio);
                System.out.println("Disponibilidad: " + estado);
                System.out.println("----------------------------------");
            }

            System.out.println("\nProceso completado correctamente.");

        } catch (Exception e) {

            System.out.println("Error en el scraping.");
            System.out.println("Detalle: " + e.getMessage());

        }
    }
}