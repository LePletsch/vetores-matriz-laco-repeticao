import java.util.Scanner;

public class JogoDaVelha {
    public static void main(String[] args) {
        char tabuleiro[][] = new char[3][3];
        Scanner sc = new Scanner(System.in);

        System.out.println("Jogo da Velha:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                tabuleiro[i][j] = '*';
                System.out.print(" " + tabuleiro[i][j] + " ");
            }
            System.out.println();
        }
            boolean continuar = true;

            do {

                for (int i = 0; i < 2; i++) {
                    System.out.println("Jogagor " + (i+1) + " escolha uma posicao");
                    System.out.println("Informe uma linha: ");
                    int linhaEscolhida = sc.nextInt();

                    System.out.println("Informe a coluna: ");
                    int colunaEscolhida = sc.nextInt();

                    for (int j = 0; j < 1; j++){
                    char valorEscolhidoX = tabuleiro[linhaEscolhida - 1][colunaEscolhida - 1];
                    if (valorEscolhidoX == '*' && i == 0) {
                        tabuleiro[linhaEscolhida - 1][colunaEscolhida - 1] = 'X';
                    } else if (valorEscolhidoX == '*') {
                        tabuleiro[linhaEscolhida - 1][colunaEscolhida - 1] = 'O';
                    }
                    }
                    for (int j = 0; j < 3; j++) {
                        for (int k = 0; k < 3; k++) {
                            System.out.print(" " + tabuleiro[j][k] + " ");
                        }

                        System.out.println();

                    }

                    if (verificarVencedor(tabuleiro) != '*') {
                        continuar = false;
                    }

                }
            } while (continuar);
        System.out.println("Jogador " + verificarVencedor(tabuleiro) + " ganhou!");


    }

    public static char verificarVencedor(char[][] tabuleiro) {

        char[][] linhasParaChecar = {
                { tabuleiro[0][0], tabuleiro[0][1], tabuleiro[0][2] },
                { tabuleiro[1][0], tabuleiro[1][1], tabuleiro[1][2] },
                { tabuleiro[2][0], tabuleiro[2][1], tabuleiro[2][2] },
                { tabuleiro[0][0], tabuleiro[1][0], tabuleiro[2][0] },
                { tabuleiro[0][1], tabuleiro[1][1], tabuleiro[2][1] },
                { tabuleiro[0][2], tabuleiro[1][2], tabuleiro[2][2] },
                { tabuleiro[0][0], tabuleiro[1][1], tabuleiro[2][2] },
                { tabuleiro[0][2], tabuleiro[1][1], tabuleiro[2][0] }
        };

        for (char[] linha : linhasParaChecar) {
            if (linha[0] != '*' && linha[0] == linha[1] && linha[1] == linha[2]) {
                return linha[0];
            }
        }

        return '*';
    }

}
