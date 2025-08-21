package atividade; 

public class Idade {
     public static void main(String[] args) {
        int idade[] = {5, 11, 15, 17, 18, 26, 45, 36, 66, 70};

        for(int i = 0; i < idade.length; i++) {
            if(idade[i] > 18) {
                System.out.printf("Você tem %d anos de idade. Você é maior de 18 anos! \n", idade[i]);
            }
        }
    }
}
