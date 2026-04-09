public class Exercicio1 {
    public static void main(String[] args) {
        // Exercicio1

        double nota1, nota2;

        nota1 = 7.5;
        nota2 = 9.0;

        double media = (nota1 + nota2 ) / 2.0;

        if (media >= 7.0){
            System.out.println ("Aprovado");
        }

        else {
            System.out.println("Reprovado");
        }

        System.out.println((media >= 7.0) ? "Aprovado" : "Reprovado");
    }


}


