import java.util.Scanner;
import java.util.Arrays;

public class PositivosNegativosZerosExerc48 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int positivo = 0;
        int negativo = 0;
        int zeros = 0;

        System.out.println("----- Positivos, negativos e zeros -----");
        System.out.println("Valores: ");
        String valores = entrada.nextLine();

        int[] numeros = Arrays.stream(valores.split(","))
                              .map(String::trim)
                              .mapToInt(Integer::parseInt)
                              .toArray();

        for (int i : numeros) {
            if (i > 0) {
                positivo++;
            }else if (i < 0) {
                negativo++;
            }else{
                zeros++;
            }
        }
        System.out.println("\nPositivos: "+ positivo);
        System.out.println("Negativos: "+ negativo);
        System.out.println("Zeros: "+ zeros);

        System.out.println(" ");
        entrada.close();
    }
}
