import java.util.Scanner;

public class SomaLinhasColunas {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] matriz = new int[3][3];

        int coluna = 0;
        int[] somaLinhas = new int[3];
        int[] somaColunas = new int[3];

        do {
            for (int i = 0; i < 3; i++) {
                System.out.println("Informe o valor da linha " + (i + 1) + " na coluna " + (coluna + 1));
                matriz[i][coluna] = sc.nextInt();
                somaLinhas[i] = somaLinhas[i] + matriz[i][coluna];
            }

            for (int i = 0; i < 3; i++) {
                somaColunas[coluna] = somaColunas[coluna] + matriz[i][coluna];
            }

            for (int i = 0; i < 1; i++) {
                coluna = coluna + 1;
            }

        } while (coluna < 3);

        System.out.println("Matriz: ");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < somaLinhas.length; i++) {
            System.out.println("Soma da linha " + (i+1) + " : " + somaLinhas[i]);
        }

        for (int i = 0; i < somaLinhas.length; i++) {
            System.out.println("Soma da coluna " + (i+1) + " : " + somaColunas[i]);
        }
    }
}
