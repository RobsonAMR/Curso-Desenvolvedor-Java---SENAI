public class MultiplosDeTres {
    public static void main(String[] args) {
        int inicio = 1;
        int fim = 100;

        System.out.printf("Múltiplos de 3 entre %d e %d:%n", inicio, fim);
        for (int i = inicio; i <= fim; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
    }
}
