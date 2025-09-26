import java.util.Scanner;

public class RankingNotas {
    public static void main(String[] args) {
        double[][] notas = new double[5][2];
        int coluna = 0;

        Scanner sc = new Scanner(System.in);

        double[] somaLinhas = new double[5];

        do {
            for (int i = 0; i < 5; i++) {
                System.out.println("Informe a " + (coluna + 1) + " nota do " + (i + 1) + " aluno: ");
                notas[i][coluna] = sc.nextInt();
                somaLinhas[i] = somaLinhas[i] + notas[i][coluna];
            }

            for (int i = 0; i < 1; i++) {
                coluna = coluna + 1;
            }

        } while (coluna < 2);

        System.out.println("Matriz com as Notas: ");
        for (int i = 0; i < notas.length; i++) {
            for (int j = 0; j < notas[i].length; j++) {
                System.out.print(notas[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < somaLinhas.length; i++) {
            System.out.println("Media do aluno " + (i+1) + " : " + (somaLinhas[i]/2));
        }


    }
}
