import java.util.Scanner;
import java.util.Arrays;

public class MediaDezNotasExerc47 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        float soma = 0;
        float media;

        System.out.println("----- Média de Dez notas -----");
        System.out.println("Notas: ");
        String notas = entrada.nextLine();

        int[] numeros = Arrays.stream(notas.split(","))
                              .map(String::trim)
                              .mapToInt(Integer::parseInt)
                              .toArray();

        for (int i : numeros) {
            soma += i;
        }

        media = soma / numeros.length;

        System.out.println("\nMédia: "+ media);

        entrada.close();
    }
    
}
