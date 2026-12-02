public class ImprimeIntervalo {
    public static void main(String[] args) {
        int inicio = 150;
        int fim = 300;

        System.out.printf("Intervalo de %d a %d:%n", inicio, fim);
        for (int i = inicio; i <= fim; i++) {
            System.out.println(i);
        }
    }
}
