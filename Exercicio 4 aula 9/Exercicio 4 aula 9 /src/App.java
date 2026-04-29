//Alexander Rafael Goudet Costa RA 1261949913
//Contando numero pares 

public class App {
    public static int contarPares(int[] array) {
        int contador = 0 ;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                contador++;
            }
        }
        return contador;
    }

    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5};
        int quantidadePares = contarPares(numeros);
        System.out.println("Quantidade de números pares: " + quantidadePares);
    }
        }
