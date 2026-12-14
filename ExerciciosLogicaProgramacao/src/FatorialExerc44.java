import java.util.Scanner;

public class FatorialExerc44 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("----- Fatorial -----");
        System.out.print("Número: ");
        int numero = entrada.nextInt();
        int fatorial = 1;

        if (numero == 0) {
            System.out.println("0! = 1");
        }else if (numero > 0) {
            for(int i = numero; i >= 1; i--){
                fatorial *= i;
            }
            System.out.println(numero+"! = "+fatorial);
        }

        entrada.close();
    }
}
