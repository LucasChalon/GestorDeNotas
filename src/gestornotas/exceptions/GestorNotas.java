package gestornotas.exceptions;

public class GestorNotas {
    public static void validarNota(double nota) throws NotaInvalidaException {

        if (nota < 0 || nota > 10) {

           throw new NotaInvalidaException("La nota debe estar entre 0 y 10 ");
        }
        System.out.println("Nota (" + nota + ") guardada correctamente");
    }

}
