public class Fatoriais {
    public static void main(String[] args) {
        int inicio = 1;
        int fim = 10;
        int fatorial = 1;

        for (int i = inicio; i <= fim; i++) {
            fatorial *= i;
           System.out.printf("%d! = %d%n", i, fatorial);
        }      
    }
}
