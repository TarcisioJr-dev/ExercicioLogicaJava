import java.util.Scanner;
import java.util.Arrays;

public class ParesImparesExerc49 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int pares = 0;
        int impares = 0;

        System.out.println("----- Pares e Ímpares -----");
        System.out.println("Valores: ");
        String valores = entrada.nextLine();

        int[] numeros = Arrays.stream(valores.split(","))
                              .map(String::trim)
                              .mapToInt(Integer::parseInt)
                              .toArray();

        for (int i : numeros) {
            if (i % 2 == 0) {
                pares ++;
            }else{
                impares ++;
            }
        }
        entrada.close();
        System.out.println("\nPares: "+pares);
        System.out.println("Ímpares: "+impares);
        System.out.println(" ");
    }
}
