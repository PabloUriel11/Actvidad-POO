import java.util.Arrays;

public class OrdenamientoInsercion {

    public static void ordenarPorInsercion(int[] arreglo) {
        // Recorremos desde la segunda posición (índice 1)
        for (int i = 1; i < arreglo.length; i++) {
            int valorActual = arreglo[i];
            int j = i - 1;

            // Desplazamos a la derecha los elementos mayores al valorActual
            while (j >= 0 && arreglo[j] > valorActual) {
                arreglo[j + 1] = arreglo[j];
                j--;
            }

            // Insertamos el valor en su posición correcta
            arreglo[j + 1] = valorActual;
            
            // Imprimimos cada iteración para verificar el proceso
            System.out.println("Iteración " + i + ": " + Arrays.toString(arreglo));
        }
    }

    public static void main(String[] args) {
        int[] idsRegistros = {905, 210, 550, 102, 443};
        
        System.out.println("Arreglo original: " + Arrays.toString(idsRegistros));
        ordenarPorInsercion(idsRegistros);
        System.out.println("Arreglo ordenado: " + Arrays.toString(idsRegistros));
    }
}