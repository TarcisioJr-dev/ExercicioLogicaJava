import java.util.Scanner;
import java.util.Arrays;
//pagina 55;

public class SomaCincoValoresExerc46 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("----- Soma de cinco valores -----");
        System.out.println("Valores: ");
        String valores = entrada.nextLine();
        int soma = 0;

        int[] numeros = Arrays.stream(valores.split(","))
                                .map(String::trim)
                                .mapToInt(Integer::parseInt)
                                .toArray();
        
        for (int i : numeros) {
            soma += i;
        }
        System.out.println("\nSoma: "+soma);

        entrada.close();
    }
}
