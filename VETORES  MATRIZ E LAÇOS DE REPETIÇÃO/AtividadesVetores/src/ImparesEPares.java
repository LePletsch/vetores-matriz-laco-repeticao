import java.util.Random;

public class ImparesEPares {

    public static void main(String[] args) {

        int[] numeros = new int[15];
        Random sorteio = new Random();

        for (int i = 0; i < numeros.length; i++) {

                numeros[i] = sorteio.nextInt(100);
            }


        System.out.println("Números Pares: ");
        for (int i = 0; i < 15; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i]);
            }
        }

        System.out.println("Números Impares: ");
        for (int i = 0; i < 15; i++) {
            if (numeros[i] % 2 != 0) {
                System.out.println(numeros[i]);
            }
        }
    }
}
