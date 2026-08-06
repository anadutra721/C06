import java.util.Scanner;

public class Lanche {
    public static void main(String[] args){

        Scanner entrada = new Scanner(System.in);

        System.out.print("Entre com o número de lanche 1: ");
        int lanche1 = entrada.nextInt();

        System.out.print("Entre com o número de lanche 2: ");
        int lanche2 = entrada.nextInt();

        System.out.print("Entre com o número de lanche 3: ");
        int lanche3 = entrada.nextInt();

        int soma = lanche1 + lanche2 + lanche3;
        double media = (double) soma / 3.0;

        System.out.println("O número de lanches consumidos é: " + soma);
        System.out.println("A média de lanches consumidos: " + media);

        entrada.close();

    }
}
