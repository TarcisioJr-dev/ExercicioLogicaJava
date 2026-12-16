import java.util.Scanner;
import java.util.Arrays;
// pagina 61;

public class PesquisaIdadesExerc52 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float media;
        int soma = 0;
        int menor18 = 0;
        int mais60 = 0;

        System.out.println("----- Pesquisa de idades -----");
        System.out.println("Idades: ");
        String entrada = scanner.nextLine();

        int[] idades = Arrays.stream(entrada.split(","))
                             .map(String::trim)
                             .mapToInt(Integer::parseInt)
                             .toArray();

        for (int i : idades) {
            soma += i;
            if (i < 18) {
                menor18++;
            }else if (i >= 60) {
                mais60++;
            }
        }
        media = soma / idades.length;

        System.out.println("\nMédia: "+ media);
        System.out.println("Menores de 18: "+ menor18);
        System.out.println("Com 60 anos ou mais: "+ mais60);
        System.out.println(" ");

        scanner.close();
    }
}
