package br.com.calculadora;

public class Operacoes {


    // Calculadora  BÁSICA


    public double somar(double a, double b) {
        return a + b;
    }

    public double subtrair(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    public double dividir(double a, double b) {

        if (b == 0) {
            throw new ArithmeticException("Divisão por zero");
        }

        return a / b;
    }

    public double porcentagem(double a) {
        return a / 100;
    }

    public double inverterSinal(double a) {
        return -a;
    }
   //Calculadora CIENTÍFICA

    public double raizQuadrada(double a) {

        if (a < 0) {
            throw new ArithmeticException("Raiz inválida");
        }

        return Math.sqrt(a);
    }


    public double quadrado(double a) {
        return Math.pow(a, 2);
    }

    public double potencia(double a, double b) {
        return Math.pow(a, b);
    }


    public double seno(double a) {
        return Math.sin(Math.toRadians(a));
    }


    public double cosseno(double a) {
        return Math.cos(Math.toRadians(a));
    }


    public double tangente(double a) {

        double radianos = Math.toRadians(a);

        if (Math.abs(Math.cos(radianos)) < 0.000000000001) {
            throw new ArithmeticException("Tangente indefinida");
        }

        return Math.tan(radianos);
    }

    public double logaritmo(double a) {

        if (a <= 0) {
            throw new ArithmeticException("Logaritmo inválido");
        }

        return Math.log10(a);
    }


    public double logaritmoNatural(double a) {

        if (a <= 0) {
            throw new ArithmeticException("Logaritmo inválido");
        }

        return Math.log(a);
    }

    public double fatorial(double a) {

        if (a < 0 || a != Math.floor(a) || a > 170) {
            throw new ArithmeticException("Fatorial inválido");
        }

        double resultado = 1;

        for (int i = 2; i <= a; i++) {
            resultado *= i;
        }

        return resultado;
    }

    public double inverso(double a) {
        return dividir(1, a);
    }


    public double pi() {
        return Math.PI;
    }

    public double euler() {
        return Math.E;
    }
}
