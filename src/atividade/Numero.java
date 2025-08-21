package atividade;

public class Numero {
     public static void main(String[] args) {
        int[] numeros = {5,10,15,20,25,30,35,40,45,50};

        System.out.println("Números pares sendo exibidos");

        for(int i = 0; i < numeros.length; i++) {
            if(numeros[i] % 2 == 0) {
                System.out.println(numeros[i]);
            }
        }
    }
}
