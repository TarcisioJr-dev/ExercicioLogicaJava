import java.util.Scanner;

public class SequenciaFibonacciExerc45 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("----- Sequência de Fibonacci -----");
        System.out.print("Quantidade de termos: ");
        int numTermos = entrada.nextInt();
        int seqFib = 0;
        int F0 = 0;
        int F1 = 1;

        for(int i = 0; i < numTermos; i++){
            System.out.print(seqFib+" ");
            seqFib += F1;
            F1 = F0;
            F0 = seqFib;
        }

        entrada.close();
    }
}
