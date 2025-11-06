import gestornotas.exceptions.GestorNotas;
import gestornotas.exceptions.NotaInvalidaException;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] nombresMaterias = {
                "Programacion",
                "Matematicas",
                "Algebra",
                "Fisica",
                "Estructura de Datos"
        };

        System.out.println("GESTOR DE NOTAS");
        System.out.println("");

        for (int i = 0; i < nombresMaterias.length; i++) {

            String materiaActual = nombresMaterias[i];
            double nota = -1; // inicializo la nota

            boolean entradaValida = false;


            while (!entradaValida) {
                System.out.println("\nIngrese la nota para " + materiaActual + "( entre 0 y 10: ");

                try {

                    if (scanner.hasNextDouble()) {
                        nota = scanner.nextDouble();
                        scanner.nextLine();

                        GestorNotas.validarNota(nota);

                        entradaValida = true;
                        System.out.println("Nota de " + materiaActual + " registrada");

                    } else {
                        scanner.nextLine();
                        throw new InputMismatchException();
                    }
                } catch (NotaInvalidaException e) {
                    System.err.println("\n ERROR: NOTA INVALIDA " + e.getMessage());

                } catch (InputMismatchException e) {
                    System.err.println("\n ERROR: LA NOTA DEBER SER UN VALOR NUMERICO");

                } catch (Exception e) {
                    System.err.println("\n ERROR INESPERADO: " + e.getMessage());

                }


            }
        }
        scanner.close();
        System.out.println("\nValidacion de las notas finalizada.");


    }
}
