import java.util.Random;
import java.util.Scanner;

public class BatalhaNaval {
    public static void main(String[] args) {

        int linha = 7;
        int coluna = 7;
        char[][] mar = new char[linha][coluna];
        Random sorteio = new Random();

        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < mar.length; i++) {
            for (int j = 0; j < mar[i].length; j++) {
                mar[i][j] = '*';
                System.out.print(" * ");
            }

            System.out.println();

        }
        System.out.println();

        int naviosEscondidos = 0;

        while (naviosEscondidos < 3) {

            int linhaSorteio = sorteio.nextInt(linha);
            int colunaSorteio = sorteio.nextInt(coluna);
            char Posicao = mar[linhaSorteio][colunaSorteio];

            if (Posicao == '*') {
                mar[linhaSorteio][colunaSorteio] = '0';
            }

            naviosEscondidos++;
        }

        //for apenas para teste, apagar depois
        for (int i = 0; i < linha; i++) {
            for (int j = 0; j < coluna; j++) {
                System.out.print(" " + mar[i][j] + " ");
            }

            System.out.println();

        }

        boolean continuar = true;
        int naviosEncontrados = 0;

        do {
            System.out.println("Navios escondidos: " + (3-naviosEncontrados));
            System.out.println("Informe uma linha: ");
            int linhaEscolhida = sc.nextInt();

            System.out.println("Informe a coluna: ");
            int colunaEscolhida = sc.nextInt();

            char valorEscolhido = mar[linhaEscolhida - 1][colunaEscolhida - 1];

            if (valorEscolhido == '0') {
                System.out.println("Navio encontrado!");
                naviosEncontrados++;
            } else {
                System.out.println("Nenhum navio encontrado!");
            }

            if (naviosEncontrados == 3) {
                System.out.println("Parabens voce encontrou todos os navios!");
                continuar = false;
            }

        } while (continuar);

    }
}
