
public class Operacoes {

    // Adição
    public double somar(double a, double b) {
        return a + b;
    }

    // Subtração
    public double subtrair(double a, double b) {
        return a - b;
    }

    // Multiplicação
    public double multiplicar(double a, double b) {
        return a * b;
    }

    // Divisão
    public double dividir(double a, double b) {

        if (b == 0) {
            throw new ArithmeticException("Nao e possivel dividir por zero!");
        }

        return a / b;
    }
}
