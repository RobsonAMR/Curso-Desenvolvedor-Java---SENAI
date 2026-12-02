public class LimitesFatorial {
    public static void main(String[] args) {
        int inicio = 1;
        int fim = 40;
        long fatorial = 1;

        for (int i = inicio; i <= fim; i++) {
            fatorial *= i;
           System.out.printf("%d! = %,d%n", i, fatorial);
        }      
    }
}
