public class ImprimeSoma {  
    public static void main(String[] args) {
        int inicio = 1;
        int fim = 1000;
        int soma = 0;

        for (int i = inicio; i <= fim; i++) {
            soma += i;
        }

        System.out.printf("Soma dos números de %d a %d: %d%n", inicio, fim, soma);
    }
    
}
