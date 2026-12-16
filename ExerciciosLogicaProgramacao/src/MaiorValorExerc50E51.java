import java.util.Scanner;
import java.util.Arrays;

public class MaiorValorExerc50E51 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int maiorValor;
        int menorValor;

        System.out.println("----- Maior valor informado -----");
        System.out.println("Valores: ");
        String valores = entrada.nextLine();

        int[] numeros = Arrays.stream(valores.split(","))
                              .map(String::trim)
                              .mapToInt(Integer::parseInt)
                              .toArray();

        maiorValor = numeros[0];
        menorValor = numeros[0];

        for (int i : numeros) {
            if (maiorValor < i) {
                maiorValor = i;
            }
            if (menorValor > i) {
                menorValor = i;
            }
        }

        System.out.println("\nMaior Valor: "+ maiorValor);
        System.out.println("Menor valor: "+menorValor);
        System.out.println(" ");
        entrada.close();
    }
}
