import java.util.Scanner;

public class Exercício4 {

    public static void main(String[] args){

        Scanner entrada = new Scanner(System.in);

        int num_alunos;

        System.out.print("Entre com o número de alunos matriculados em C06 ");
        num_alunos = entrada.nextInt();

        switch(num_alunos){
            case 10,20:
                System.out.println("Sala |-16");
            break;

            case 30:
                System.out.println("Sala |-22");
            break;
            default:
                System.out.println("Número de alunos inválido");
        }
        entrada.close();
    }

}

