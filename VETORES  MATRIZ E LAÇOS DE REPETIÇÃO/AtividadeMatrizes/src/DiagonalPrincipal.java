import java.util.Random;

public class DiagonalPrincipal {
    public static void main(String[] args) {

        int[][] matriz = new int[4][4];
        Random sorteio = new Random();

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = sorteio.nextInt(100);
            }
        }

        System.out.println("Matriz Diagonal Principal:");

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                if (i == j) {
                    System.out.print(matriz[j][j]);
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }

    }
}
