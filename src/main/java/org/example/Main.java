package org.example;

import java.util.Scanner;
import java.util.Locale; // Importante para los decimales

public class Main {
    public static void main(String[] args) {
        // Configuramos para que siempre use punto decimal (.) sin importar el país
        Scanner lectura = new Scanner(System.in).useLocale(Locale.US);
        ConsultaMoneda consulta = new ConsultaMoneda();
        int opcion = 0;

        while (opcion != 7) {
            System.out.println("******************************************");
            System.out.println("Sea bienvenido al Conversor de Moneda =]");
            System.out.println("1) Dólar =>> Peso argentino\n" +
                    "2) Peso argentino =>> Dólar\n" +
                    "3) Dólar =>> Real brasileño\n" +
                    "4) Real brasileño =>> Dólar\n" +
                    "5) Dólar =>> Peso colombiano\n" +
                    "6) Peso colombiano =>> Dólar\n" +
                    "7) Salir");
            System.out.print("Elija una opción válida: ");

            try {
                String entradaOpcion = lectura.nextLine();
                opcion = Integer.parseInt(entradaOpcion);

                if (opcion == 7) break;

                String monedaBase = "";
                String monedaDestino = "";

                switch (opcion) {
                    case 1 -> { monedaBase = "USD"; monedaDestino = "ARS"; }
                    case 2 -> { monedaBase = "ARS"; monedaDestino = "USD"; }
                    case 3 -> { monedaBase = "USD"; monedaDestino = "BRL"; }
                    case 4 -> { monedaBase = "BRL"; monedaDestino = "USD"; }
                    case 5 -> { monedaBase = "USD"; monedaDestino = "COP"; }
                    case 6 -> { monedaBase = "COP"; monedaDestino = "USD"; }
                    default -> {
                        System.out.println("Opción no válida");
                        continue;
                    }
                }

                System.out.print("Ingrese el valor que desea convertir: ");
                String entradaValor = lectura.nextLine();
                double valor = Double.parseDouble(entradaValor);

                Moneda moneda = consulta.buscarMoneda(monedaBase);

                if (moneda.conversion_rates().containsKey(monedaDestino)) {
                    double tasa = moneda.conversion_rates().get(monedaDestino);
                    double resultado = valor * tasa;

                    System.out.printf("El valor %.2f [%s] corresponde al valor final de =>>> %.2f [%s]%n",
                            valor, monedaBase, resultado, monedaDestino);
                } else {
                    System.out.println("Error: Moneda de destino no encontrada en la API.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Por favor, ingrese un número válido.");
            } catch (Exception e) {
                System.out.println("Ocurrió un error inesperado: " + e.getMessage());
            }
        }
        System.out.println("Programa finalizado. ¡Hazaña lograda!");
    }
}