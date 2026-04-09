public class Exercicio6 {
    public static void main(String[] args) {
        double salario = 3500.00;
        double aliquota;

        if (salario <= 1518.00) {
            aliquota = 0.075;
        } else if (salario <= 2793.88) {
            aliquota = 0.09;
        } else if (salario <= 4190.83) {
            aliquota = 0.12;
        } else {
            aliquota = 0.14;
        }

        double desconto = salario * aliquota;
        double salarioLiquido = salario - desconto;

        System.out.println("--- Resultado If/Else ---");
        System.out.printf("Salário: R$ %.2f | Alíquota: %.1f%% | Desconto: R$ %.2f | Líquido: R$ %.2f%n",
                salario, (aliquota * 100), desconto, salarioLiquido);

// Com SWTICH

        int faixa;
        if (salario <= 1518.00) faixa = 1;
        else if (salario <= 2793.88) faixa = 2;
        else if (salario <= 4190.83) faixa = 3;
        else faixa = 4;

        aliquota = switch (faixa) {
            case 1 -> 0.075;
            case 2 -> 0.09;
            case 3 -> 0.12;
            case 4 -> 0.14;
            default -> 0.0;
        };

        double valorDesconto = salario * aliquota;
        System.out.printf("Salário: R$ %.2f | Desconto: R$ %.2f%n", salario, valorDesconto);

    }
}



