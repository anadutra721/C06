import java.util.Scanner;

public class Exercicio3 {

    public static void main(String[] args){

        Scanner entrada = new Scanner(System.in);

        int npa, np3;

        System.out.print("Entre com a nota NPA: ");
        npa = entrada.nextInt();

        if(npa >= 60){
            System.out.println("Aprovado");
        } else{
            System.out.println("Fazer a NP3");
        }

        System.out.print("Entre com a nota NP3: ");
        np3 = entrada.nextInt();

        if((np3 + npa)/2 >= 50){
            System.out.println("Aprovado");
        } else{
            System.out.println("Reprovado");
        }

        entrada.close();
    }

}

