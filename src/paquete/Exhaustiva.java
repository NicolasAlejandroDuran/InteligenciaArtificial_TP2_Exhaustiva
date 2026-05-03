package paquete;

import java.util.LinkedList;
import java.util.Queue;

public class Exhaustiva {

    public static void main(String[] args) {
        Estado estadoInicial = new Estado(0.00); // Posición inicial teórica B
        Estado resultado = buscarPrimeroEnAnchura(estadoInicial);

        if (resultado != null) {
            System.out.println("Posición de montaje encontrada: " + resultado);
        } else {
            System.out.println("No se encontró la posición de montaje dentro del rango definido.");
        }
    }

    public static Estado buscarPrimeroEnAnchura(Estado estadoInicial) {
        double incremento = 0.01;
        double rangoMaximo = 1.00;
        double posicionRealA = 0.50;
        double tolerancia = 0.005;

        Queue<Estado> cola = new LinkedList<>();
        cola.add(estadoInicial);

        int nivel = 1;

        while (nivel * incremento <= rangoMaximo) {
            double desplazamiento = nivel * incremento;

            Estado derecha = new Estado(estadoInicial.getX() + desplazamiento);
            Estado izquierda = new Estado(estadoInicial.getX() - desplazamiento);

            cola.add(derecha);
            cola.add(izquierda);

            while (!cola.isEmpty()) {
                Estado actual = cola.poll();

                System.out.println("Explorando posición: " + actual);

                if (esPosicionCorrecta(actual, posicionRealA, tolerancia)) {
                    return actual;
                }
            }

            nivel++;
        }

        return null;
    }

    private static boolean esPosicionCorrecta(Estado estado, double posicionRealA, double tolerancia) {
        return Math.abs(estado.getX() - posicionRealA) <= tolerancia;
    }
}

class Estado {
    private double x;

    public Estado(double x) {
        this.x = x;
    }

    public double getX() {
        return x;
    }

    @Override
    public String toString() {
        return "Posición sobre H = " + String.format("%.2f", x);
    }
}