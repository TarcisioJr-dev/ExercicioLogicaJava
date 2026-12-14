import java.util.Scanner;

public class Somatorio1ateNExerc43 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("----- Somatório de 1 até N -----");
        System.out.print("N: ");
        int n = entrada.nextInt();
        int soma = 0;
        
        for(int i = 1; i <= n; i++){
            soma += i;
        }

        System.out.println("\nSoma: "+soma);

        entrada.close();

    }
}
