public class Fibonacci {
    public static void main(String[] args) {

        int anterior = 0;
        int atual = 1;
        int proximo;
        int limite = 100;

        System.out.print(anterior);

        while (atual <= limite) {
            System.out.print(" - " + atual);

            proximo = anterior + atual;
            anterior = atual;
            atual = proximo;
        }

        System.out.println(" - " + atual);
    }
}