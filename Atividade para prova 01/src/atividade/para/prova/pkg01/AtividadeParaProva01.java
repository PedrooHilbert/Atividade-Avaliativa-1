/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atividade.para.prova.pkg01;

import java.util.Scanner;

/**
 *
 * @author Pedro
 */
public class AtividadeParaProva01 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner entrada = new Scanner(System.in);

        int sala[][] = new int[6][8];

        int opcao = 0;
        int  a, f, i, j;

        while (opcao != 5) {

            System.out.println("1 Reservar assento\n2 Cancelar reserva \n3 Exibir mapa da sala\n4 Exibir quantidade de assentos livres e ocupados \n5 sairaa");
             opcao = entrada.nextInt();

        if (opcao == 1) {
                System.out.println("Escolha a Fileira e o numero de assento");
                System.out.print("fila ");
                f = entrada.nextInt();
                 System.out.print("assento ");
                a = entrada.nextInt();

                if (sala[f][a] == 0) {
                    sala[f][a] = 1;
                    System.out.println("Reservado");
                }
                else {
                    System.out.println("Seu assento está ocupado");
                }
            }

           if (opcao == 2) {
                System.out.println("Cancelar sua reserva");
              f = entrada.nextInt();
              a = entrada.nextInt();

                if (sala[f][a] == 1) {
                    sala[f][a] = 0;
                    System.out.println("Assento cacelado ");
                }
                else {
                    System.out.println("assento vazio");
                }

            }

                     if (opcao == 3) {

                           i = 0;
                           j = 0;
                          
                  while (i < 6) {
                      j = 0;

                 while (j < 8) {

                        System.out.print(sala[i][j] + " ");
                        j++;

                    }

                    System.out.println();
                    i++;
                }
            }

            if (opcao == 4) {
                i  = 0;
                j = 0;
                
                int livres = 0;
                int ocupados = 0;

                while (i < 6) {

                    j = 0;
                while (j < 8) {

                        if (sala[i][j] == 0) {
                            livres = livres + 1;
                        } else {
                            ocupados = ocupados + 1;
                        }

                        j++;
                    }

                    i++;
                }
                double percentual;
                percentual = (ocupados * 100.0) / 48;

                System.out.println("livres " + livres);
                System.out.println("ocupados " + ocupados);
                System.out.println("Percentual de ocupacao: " + percentual);

                
            }
              System.out.println("Entrada invalida");
        }
        

    }
}