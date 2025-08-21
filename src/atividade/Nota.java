package atividade;

import java.util.Scanner;

public class Nota {
     public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        double nota[] = new double[10];
        double maiorNota = 0;
        
        for (int i = 0; i < nota.length; i ++) {
            System.out.println("Digite a nota: ");
            nota[i] = entrada.nextDouble();

        if(nota[i] > maiorNota) {
            maiorNota = nota[i];
        }

        }
        System.out.println("A maior nota é: " + maiorNota);
        entrada.close();
    }
}