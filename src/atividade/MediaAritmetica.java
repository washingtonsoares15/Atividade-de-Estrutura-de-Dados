package atividade;
public class MediaAritmetica {
    public static void main(String[] args) {
        double mediaN[] = {5.5, 10.0, 7.5, 6.0};
        double soma = 0; 

        for(int i = 0; i < mediaN.length; i++) {
            soma += mediaN[i];
        }
        double media = soma / mediaN.length;
        System.out.printf("A média das notas é: %.2f", media);
    }
}
