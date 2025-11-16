package Programa;

import Dominio.Carro;

import java.util.Scanner;

public class carroTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nBem-vindo a um simulador de jogo de carro basico\uD83C\uDFCE\uFE0F! ");

        System.out.print("\nPrimeiro me fala seu carro que você deseja correr:");
        String modelo = sc.nextLine();


        System.out.print("\nAgora me fale a marca do seu carro: ");
        String marca = sc.nextLine();

        System.out.print("\nAgora me fale quanto KM por hora você vai ta na sua nave\uD83D\uDE0E:");
        int velocidade = sc.nextInt();

        Carro car = new Carro(modelo, marca, velocidade);

        car.exibirInfo();

        System.out.println("\nDeseja continuar?\n1 - sim\n2 - não");
        int opcao1 = sc.nextInt();

        if(opcao1 == 1){
            System.out.println("Vamos continuar então!!");
        }

        else if(opcao1 ==2){
            System.out.println("Obrigado por usar nosso programa, volte sempre!!!");
            System.exit(0);
        }
        else{
            System.out.println();
            System.exit(0);
        }

        boolean rodando = true;

        while(rodando){
            System.out.println("\nAgora vou te ar umas opções para continuar o jogo!");

            System.out.println("\nOpções:\n1 - acelerar\n2 - frear\n3 - parar e estacionar\n4 - sair");
            int opcao2 = sc.nextInt();


                if(opcao2 == 1) {

                    System.out.println("\nQuantos km você deseja acelerar?");
                    car.acelerar(sc.nextInt());

                    car.exibirInfo();
                }

                else if(opcao2 == 2) {
                    System.out.println("\nQuantos km você deseja frear?");
                    car.frear(sc.nextInt());

                    car.exibirInfo();
                }

                else if(opcao2 == 3) {
                    System.out.println("\nVocê é craque mesmo em!");
                }

                else if(opcao2 == 4) {
                    rodando = false;
                    break;
                }

                else{
                    System.out.println("Resposta invalida!");

                }
        }
    }
}
