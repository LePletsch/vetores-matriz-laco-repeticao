import java.util.Random;

public class TranspostaMatriz {
    public static void main(String[] args) {
        int[][] matriz = new int[3][2];
        Random sorteio = new Random();

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] = sorteio.nextInt(10);
            }
        }

        System.out.println("Matriz Normal:");

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        int[][] matrizTransposta = new int[2][3];

        for (int i = 0; i < matrizTransposta.length; i++) {
            for (int j = 0; j < matrizTransposta[i].length; j++) {
                matrizTransposta[i][j] = matriz[j][i];
            }
        }

        System.out.println("Matriz Transposta:");

        for (int i = 0; i < matrizTransposta.length; i++) {
            for (int j = 0; j < matrizTransposta[i].length; j++) {
                System.out.print(matrizTransposta[i][j] + " ");
            }
            System.out.println();
        }

    }
}

