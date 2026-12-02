
import java.util.Scanner;
import java.util.InputMismatchException;

public class Calculadora {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Operacoes calculo = new Operacoes();

        double numero1, numero2;
        int opcao = -1;

        while (opcao != 0) {

            try {

                System.out.println("\n==========================");
                System.out.println("     CALCULADORA JAVA");
                System.out.println("==========================");
                System.out.println("1 - Adicao");
                System.out.println("2 - Subtracao");
                System.out.println("3 - Multiplicacao");
                System.out.println("4 - Divisao");
                System.out.println("0 - Sair");
                System.out.println("==========================");

                System.out.print("Escolha uma opcao: ");
                opcao = entrada.nextInt();

                if (opcao == 0) {
                    System.out.println("Calculadora encerrada!");
                    break;
                }

                if (opcao < 1 || opcao > 4) {
                    System.out.println("Opcao invalida!");
                    continue;
                }

                System.out.print("Digite o primeiro numero: ");
                numero1 = entrada.nextDouble();

                System.out.print("Digite o segundo numero: ");
                numero2 = entrada.nextDouble();

                switch (opcao) {

                    case 1:
                        System.out.println("Resultado: " +
                            calculo.somar(numero1, numero2));
                        break;

                    case 2:
                        System.out.println("Resultado: " +
                            calculo.subtrair(numero1, numero2));
                        break;

                    case 3:
                        System.out.println("Resultado: " +
                            calculo.multiplicar(numero1, numero2));
                        break;

                    case 4:
                        System.out.println("Resultado: " +
                            calculo.dividir(numero1, numero2));
                        break;
                }

            } catch (InputMismatchException e) {

                System.out.println("Erro: digite apenas numeros!");
                entrada.nextLine();

            } catch (ArithmeticException e) {

                System.out.println("Erro: " + e.getMessage());
            }
        }

        entrada.close();
    }
}
