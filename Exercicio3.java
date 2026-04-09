public class Exercicio3 {
    public static void main(String[] args){

        int pares = 0;
        int impares = 0;
        int i = 0;

        for (i = 0; i <= 30; i++){
            if (i % 2 == 0){
                pares++;
            }
            else{
                impares++;

            }
        }
      System.out.println("pares:" + pares);
        System.out.println("impares:" + impares);
    }
}
