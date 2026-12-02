public class Despesas {
    public static void main(String[] args){

        int janeiro = 15000;
        int fevereiro = 23000;
        int marco = 17000;

        int total = janeiro + fevereiro + marco;
        double media = total / 3.0;

       System.out.printf("Total de gastos: R$ %,.2f%n", (double) total);
       System.out.printf("Média mensal: R$ %,.2f%n", media);
    }

}