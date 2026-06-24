public class Main {
    public static void main(String[] args) {
        int[] vetor = new int[8];

        for (int i = 0; i < 8; i++) {
            vetor[i] = (int) (Math.random() * 100) + 1;
        }

        int soma = 0;

        System.out.print("Elementos do vetor: ");
        for(
                int numero:vetor)

        {
            System.out.print(numero + " ");
            soma += numero;
        }

        System.out.println("\nSoma: "+soma);
        //push
    }
}
